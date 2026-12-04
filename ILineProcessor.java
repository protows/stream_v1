package stream.v2.stream_v1;
@FunctionalInterface //лямбду можно использовать только с ровно одним абстрактным методом.
public interface ILineProcessor {
    String processLine(String line);
}