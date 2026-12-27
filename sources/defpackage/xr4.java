package defpackage;

import android.os.Build;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.attribute.FileAttribute;
public final class xr4 {
    public static ld3 a(bra braVar, kc5 kc5Var, n13 n13Var, u05 u05Var) {
        s94 s94Var = s94.a;
        try {
            System.loadLibrary("datastore_shared_counter");
            return new ld3(new ol4(braVar, new id3(n13Var, (byte) 1), u05Var), cq2.a(new hl1(s94Var, null, (byte) 3)), kc5Var, n13Var);
        } catch (SecurityException | UnsatisfiedLinkError unused) {
            return new ld3(new ol4(braVar, ml4.c, u05Var), cq2.a(new hl1(s94Var, null, (byte) 3)), kc5Var, n13Var);
        }
    }

    public static void b(File file) {
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            if (parentFile.exists() && !parentFile.isDirectory() && i46.a(parentFile.getName(), "firebaseSessions") && !parentFile.delete()) {
                yz.b(parentFile, "Failed to delete conflicting file: ");
            } else if (!parentFile.isDirectory()) {
                if (Build.VERSION.SDK_INT >= 26) {
                    try {
                        Files.createDirectories(parentFile.toPath(), new FileAttribute[0]);
                    } catch (Exception e) {
                        throw new IOException("Failed to create directory: " + parentFile, e);
                    }
                } else if (!parentFile.mkdirs() && !parentFile.isDirectory()) {
                    yz.b(parentFile, "Failed to create directory: ");
                }
            }
        }
    }
}
