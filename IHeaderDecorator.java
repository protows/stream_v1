package stream.v2.stream_v1;

@FunctionalInterface
public interface IHeaderDecorator {
    String decorate(String header);
}