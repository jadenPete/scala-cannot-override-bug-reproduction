trait Foo
trait Bar { self: Foo =>
  implicit val bar: Int = 0
}

trait Bizz extends Bar { self: Foo =>
  override val bar: Int = 42
}
