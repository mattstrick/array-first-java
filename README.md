# array-first (Java)

Get the first element or first n elements of a list. Java port of [js-array-first-clone](https://github.com/mattstrick/js-array-first-clone).

## Usage

```java
import com.mattstrick.arrayfirst.ArrayFirst;

var list = List.of("a", "b", "c", "d", "e", "f");

ArrayFirst.first(list);
// => Optional.of("a")

ArrayFirst.first(list, 1);
// => Optional.of("a")

ArrayFirst.first(list, 3);
// => List.of("a", "b", "c")
```

## API

- **`first(List<T> list)`** — Returns `Optional` of the first element.
- **`first(List<T> list, int n)`** — For n=1 returns single element in Optional; for n>1 returns first n elements as a list.

## Running tests

```bash
./gradlew test
```

## License

MIT
