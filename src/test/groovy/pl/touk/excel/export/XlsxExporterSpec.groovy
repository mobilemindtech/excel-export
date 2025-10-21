package pl.touk.excel.export

import org.junit.jupiter.api.BeforeEach

abstract class XlsxExporterSpec extends XlsxTestOnTemporaryFolder {
    XlsxExporter xlsxReporter

    @BeforeEach
    void setUpReporter() {
        xlsxReporter = new XlsxExporter(filePath)
    }

}

