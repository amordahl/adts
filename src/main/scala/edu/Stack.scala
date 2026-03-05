package edu

trait Stack[+T] {
  def pop: (T, Stack[T])
  def push[U >: T](u: U): Stack[U]
  def isEmpty: Boolean
  def peek: T
  def size: Int
}

sealed class ListStack[+T] private (items: List[T]) extends Stack[T] {
  def pop: (T, Stack[T]) = {
    (items.head, ListStack(items.tail))
  }
  def peek: T                      = items.head
  def push[U >: T](u: U): Stack[U] = ListStack(u :: items)
  def isEmpty: Boolean             = items.isEmpty
  def size: Int                    = items.size
}
object ListStack {
  def apply[T](li: List[T]) = new ListStack(li)
}

class ArrayStack[T] private (maxCapacity: Int = 16) extends Stack[T] {
  private val arr: Array[T] = Array.ofDim[T](maxCapacity)
  private var top: Int      = -1

  def peek: T                      = ???
  def pop: (T, Stack[T])           = ???
  def isEmpty: Boolean             = ???
  def push[U >: T](u: U): Stack[U] = ???
  def size: Int                    = ???
}
