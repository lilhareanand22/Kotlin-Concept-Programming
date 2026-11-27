package collection.arraylistIntenal



class MyArrayList<T> {

    private var elements: Array<Any?> = arrayOfNulls(10)

    private var size = 0

    fun add(element: T) {
        ensureCapacity(size + 1)
        elements[size] = element
        size++
    }

    private fun ensureCapacity(requiredCapacity: Int) {
        if (requiredCapacity <= elements.size) return

        val newCapacity = elements.size * 2
        elements = elements.copyOf(newCapacity)
    }

    @Suppress("UNCHECKED_CAST")
    operator fun get(index: Int): T {
        if (index !in 0 until size) {
            throw IndexOutOfBoundsException("Index: $index, Size: $size")
        }

        return elements[index] as T
    }

    @Suppress("UNCHECKED_CAST")
    fun removeAt(index: Int): T {
        if (index !in 0 until size) {
            throw IndexOutOfBoundsException("Index: $index, Size: $size")
        }

        val removedElement = elements[index] as T

        for (i in index until size - 1) {
            elements[i] = elements[i + 1]
        }

        elements[size - 1] = null
        size--

        return removedElement
    }
}

fun main() {
    val list = MyArrayList<Int>()

    list.add(10)
    list.add(20)
    list.add(30)

    println(list.get(1))
    println(list[2])
    println(list.removeAt(1))
}
