package org.example.block;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class CodeBlockTest {

    @Test
    void shouldCreateCodeBlockWithLanguage() {
        CodeBlock codeBlock = new CodeBlock("System.out.println(\"Hello\");", "java");

        assertEquals("System.out.println(\"Hello\");", codeBlock.getContent());
        assertEquals("java", codeBlock.getLanguage());
        assertEquals(
                "```java\nSystem.out.println(\"Hello\");\n```",
                codeBlock.toString()
        );
    }

    @Test
    void shouldCreateCodeBlockWithoutLanguage() {
        CodeBlock codeBlock = new CodeBlock("Hello");

        assertEquals("Hello", codeBlock.getContent());
        assertEquals("", codeBlock.getLanguage());
        assertEquals(
                "```\nHello\n```",
                codeBlock.toString()
        );
    }

    @Test
    void shouldThrowExceptionWhenContentIsNull() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new CodeBlock(null, "java")
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> new CodeBlock(null)
        );
    }

    @Test
    void shouldThrowExceptionWhenLanguageIsNull() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new CodeBlock("Hello", null)
        );
    }

    @Test
    void shouldThrowExceptionWhenLanguageContainsNewline() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new CodeBlock("Hello", "java\npython")
        );
    }

    @Test
    void shouldThrowExceptionWhenLanguageContainsCarriageReturn() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new CodeBlock("Hello", "java\rpython")
        );
    }

    @Test
    void shouldThrowExceptionWhenLanguageContainsBacktick() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new CodeBlock("Hello", "java`")
        );
    }

    @Test
    void shouldSupportEmptyContent() {
        CodeBlock codeBlock = new CodeBlock("", "java");

        assertEquals(
                "```java\n```",
                codeBlock.toString()
        );
    }

    @Test
    void shouldNotAddExtraNewlineWhenContentEndsWithNewline() {
        CodeBlock codeBlock = new CodeBlock("Hello\n", "java");

        assertEquals(
                "```java\nHello\n```",
                codeBlock.toString()
        );
    }

    @Test
    void shouldNotAddExtraNewlineWhenContentEndsWithCarriageReturn() {
        CodeBlock codeBlock = new CodeBlock("Hello\r", "java");

        assertEquals(
                "```java\nHello\r```",
                codeBlock.toString()
        );
    }

    @Test
    void shouldUseLongerBorderWhenContentContainsThreeBackticks() {
        CodeBlock codeBlock = new CodeBlock("String text = ```;", "java");

        assertEquals(
                "````java\nString text = ```;\n````",
                codeBlock.toString()
        );
    }

    @Test
    void shouldUseBorderLongerThanLongestSequenceOfBackticks() {
        CodeBlock codeBlock = new CodeBlock("``````", "java");

        assertEquals(
                "```````java\n``````\n```````",
                codeBlock.toString()
        );
    }

    @Test
    void shouldHandleSeparatedBackticks() {
        CodeBlock codeBlock = new CodeBlock("`text``more`", "java");

        assertEquals(
                "```java\n`text``more`\n```",
                codeBlock.toString()
        );
    }

    @Test
    void shouldBeEqualWhenContentAndLanguageAreTheSame() {
        CodeBlock first = new CodeBlock("Hello", "java");
        CodeBlock second = new CodeBlock("Hello", "java");

        assertEquals(first, second);
        assertEquals(first.hashCode(), second.hashCode());
    }

    @Test
    void shouldNotBeEqualWhenContentIsDifferent() {
        CodeBlock first = new CodeBlock("Hello", "java");
        CodeBlock second = new CodeBlock("World", "java");

        assertNotEquals(first, second);
    }

    @Test
    void shouldNotBeEqualWhenLanguageIsDifferent() {
        CodeBlock first = new CodeBlock("Hello", "java");
        CodeBlock second = new CodeBlock("Hello", "python");

        assertNotEquals(first, second);
    }

    @Test
    void shouldBeEqualToItself() {
        CodeBlock codeBlock = new CodeBlock("Hello", "java");

        assertEquals(codeBlock, codeBlock);
    }

    @Test
    void shouldNotBeEqualToNullOrAnotherType() {
        CodeBlock codeBlock = new CodeBlock("Hello", "java");

        assertNotEquals(null, codeBlock);
        assertNotEquals("Hello", codeBlock);
    }
}
