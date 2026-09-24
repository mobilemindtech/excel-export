package pl.touk.excel.export

abstract class XlsxExporterSpec extends XlsxTestOnTemporaryFolder {
    XlsxExporter xlsxReporter

    def setup() {
        xlsxReporter = new XlsxExporter(filePath)
    }

}
