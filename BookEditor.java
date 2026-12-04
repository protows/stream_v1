//https://github.com/practicetasks/java_tasks/blob/main/functional_style/task_1/README.md
//Задача
//Перед вами класс BookEditor, который обрабатывает текст книги как набор строк. 
//Основной метод этого класса — processText(List<String> sourceText). 
//Этот метод возвращает преобразованный набор строк, соответствующий правилам форматирования книг, принятым в издательстве.
//Отдельно преобразуется заголовок, отдельно — каждая строка текста. 
//В BookEditor хранятся специальные обработчики — за них отвечают объекты интерфейсов HeaderDecorator
//для форматирования заголовка и LineProcessor для строк.
//Мы определили реализацию каждого из обработчиков в обычных 
//Java-классах — ToUpperCaseHeaderDecorator приводит название книги к 
//верхнему регистру, а CapitalizeFirstLetterProcessor делает первую букву в каждой строке заглавной.
//Ваша задача — переписать код с использованием лямбда-функций вместо классов
//ToUpperCaseHeaderDecorator и CapitalizeFirstLetterProcessor, а также добавить новый обработчик строк, 
//который будет добавлять в конец каждой строки символ переноса строки \n.
package stream.v2.stream_v1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class BookEditor {

    private IHeaderDecorator headerDecorator;
    private List<ILineProcessor> lineProcessors = new ArrayList<>();

    public static void main(String[] args) {
        BookEditor bookEditor = new BookEditor();

        bookEditor.setHeaderDecorator(header->header.toUpperCase() + "\n");
        bookEditor.addLineProcessor(line->line.substring(0, 1).toUpperCase() + line.substring(1));
        bookEditor.addNewLineProcessor(lineProcessor->lineProcessor + "\n");

        List<String> content = Arrays.asList(
                "Приключения Java-программиста",
                "История началась рано утром, ",
                "когда программист вышел из дома, ",
                "решив выпить утренний кофе."
        );

        List<String> resultContent = bookEditor.processText(content);
        System.out.println(resultContent);
    }

    public List<String> processText(List<String> sourceText) {
        List<String> resultText = new ArrayList<>();

        String sourceHeader = sourceText.get(0);
        String decoratedHeader = headerDecorator.decorate(sourceHeader);
        resultText.add(decoratedHeader);

        for (int i = 1; i < sourceText.size(); i++) {
            String currentLine = sourceText.get(i);
            for (ILineProcessor processor : lineProcessors) {
                System.out.println("wwwww processor.processLine(currentLine) is " + processor );
                currentLine = processor.processLine(currentLine);
            }
            resultText.add(currentLine);
        }

        return resultText;
    }

    public void setHeaderDecorator(IHeaderDecorator headerDecorator) {
        this.headerDecorator = headerDecorator;
    }

    public void addLineProcessor(ILineProcessor lineProcessor) {
        this.lineProcessors.add(lineProcessor);
    }
    
    public void addNewLineProcessor(ILineProcessor lineProcessor) {
        this.lineProcessors.add(lineProcessor);
    }
}