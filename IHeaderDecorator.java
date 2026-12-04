package stream.v2;

@FunctionalInterface
public interface IHeaderDecorator {
    String decorate(String header);
}