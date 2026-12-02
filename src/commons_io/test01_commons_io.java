package commons_io;

import org.apache.commons.io.FileUtils;

import java.io.File;
import java.io.IOException;

/*commons-io工具包的使用
*
* 用工具包进行拷贝文件*/
public class test01_commons_io {
    static void main(String[] args) throws IOException {
        File src = new File("洛神赋排序.txt");
        File dest = new File("copy_洛神赋.txt");

        FileUtils.copyFile(src, dest);
    }

}
