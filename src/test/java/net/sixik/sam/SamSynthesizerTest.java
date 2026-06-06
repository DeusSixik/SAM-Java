package net.sixik.sam;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;

class SamSynthesizerTest {
    @Test
    void synthesizesWavAndPcm() {
        SamSynthesizer synthesizer = new SamSynthesizer();
        SamResult result = synthesizer.synthesize("Hello world");

        assertTrue(result.getWav().length > 44);
        assertTrue(result.getPcm().length > 0);
        assertArrayEquals(new byte[] {'R', 'I', 'F', 'F'}, new byte[] {
            result.getWav()[0], result.getWav()[1], result.getWav()[2], result.getWav()[3]
        });
    }

    @Test
    void writesWavToFile() throws Exception {
        SamSynthesizer synthesizer = new SamSynthesizer();
        Path output = Files.createTempFile("sam-test-", ".wav");
        try {
            synthesizer.synthesizeToFile("Testing file output", output);
            assertTrue(Files.size(output) > 44);
        } finally {
            Files.deleteIfExists(output);
        }
    }
}
