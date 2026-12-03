package ru.mirea.kulikov.pr6;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Objects;
import java.util.RandomAccess;

public final class DynamicArrayList<E> extends AbstractList<E> implements RandomAccess {
    private Object[] data;
    private int size;

    public DynamicArrayList() {
        this(10);
    }

    public DynamicArrayList(int capacity) {
        if (capacity < 0) throw new IllegalArgumentException("Отрицательная ёмкость.");
        data = new Object[capacity];
    }

    public DynamicArrayList(Collection<? extends E> values) {
        data = Arrays.copyOf(values.toArray(), values.size(), Object[].class);
        size = data.length;
    }

    @Override public int size() {
        return size;
    }

    @Override public E get(int index) {
        Objects.checkIndex(index, size);
        return elementAt(index);
    }

    @Override public E set(int index, E value) {
        E previous = get(index);
        data[index] = value;
        return previous;
    }

    @Override public void add(int index, E value) {
        Objects.checkIndex(index, size + 1);
        ensureCapacity(size + 1);
        System.arraycopy(data, index, data, index + 1, size - index);
        data[index] = value;
        size++;
        modCount++;
    }

    @Override public boolean addAll(Collection<? extends E> values) {
        return addAll(size, values);
    }

    @Override public boolean addAll(int index, Collection<? extends E> values) {
        Objects.checkIndex(index, size + 1);
        Object[] incoming = values.toArray();
        if (incoming.length == 0) return false;
        int newSize = Math.addExact(size, incoming.length);
        ensureCapacity(newSize);
        System.arraycopy(data, index, data, index + incoming.length, size - index);
        System.arraycopy(incoming, 0, data, index, incoming.length);
        size = newSize;
        modCount++;
        return true;
    }

    @Override public E remove(int index) {
        E previous = get(index);
        removeRange(index, index + 1);
        return previous;
    }

    @Override protected void removeRange(int fromIndex, int toIndex) {
        Objects.checkFromToIndex(fromIndex, toIndex, size);
        if (fromIndex == toIndex) return;
        int newSize = size - (toIndex - fromIndex);
        System.arraycopy(data, toIndex, data, fromIndex, size - toIndex);
        Arrays.fill(data, newSize, size, null);
        size = newSize;
        modCount++;
    }

    public void ensureCapacity(int minimum) {
        if (minimum <= data.length) return;
        long preferred = (long) data.length + Math.max(1, data.length / 2);
        int capacity = (int) Math.min(Integer.MAX_VALUE, Math.max(minimum, preferred));
        data = Arrays.copyOf(data, capacity);
    }

    public void trimToSize() {
        if (size != data.length) data = Arrays.copyOf(data, size);
    }

    @SuppressWarnings("unchecked")
    private E elementAt(int index) {
        return (E) data[index];
    }
}
