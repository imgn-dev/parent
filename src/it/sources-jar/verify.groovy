import java.util.zip.ZipFile

def jar = new File(basedir, 'target/sources-jar-1.0.0-sources.jar')
assert jar.isFile()
def zip = new ZipFile(jar)
try {
    assert zip.getEntry('be/imgn/it/Greeter.java') != null
} finally {
    zip.close()
}
