package defpackage;

import java.io.File;
public final class wd4 extends c06 implements ps4 {
    public final byte b;
    public final Object c;

    public wd4(Object obj, byte b) {
        super(0);
        this.b = b;
        this.c = obj;
    }

    @Override
    public final Object invoke() {
        switch (this.b) {
            case 0:
                Object obj = xd4.e;
                File file = (File) this.c;
                synchronized (obj) {
                    xd4.d.remove(file.getAbsolutePath());
                }
                return xbc.a;
            case 1:
                ((if5) this.c).dispose();
                return xbc.a;
            case 2:
                File file2 = (File) ((am8) this.c).invoke();
                String name = file2.getName();
                name.getClass();
                String str = "";
                int lastIndexOf = name.lastIndexOf(46, name.length() - 1);
                if (lastIndexOf != -1) {
                    str = name.substring(lastIndexOf + 1, name.length());
                }
                if (str.equals("preferences_pb")) {
                    File absoluteFile = file2.getAbsoluteFile();
                    absoluteFile.getClass();
                    return absoluteFile;
                }
                throw new IllegalStateException(("File extension for file: " + file2 + " does not match required extension for Preferences file: preferences_pb").toString());
            default:
                return ckd.c((jkc) this.c);
        }
    }
}
