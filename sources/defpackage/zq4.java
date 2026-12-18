package defpackage;

import android.os.Build;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.attribute.FileAttribute;
public final class zq4 {
    public static pc3 a(spa spaVar, kf8 kf8Var, t03 t03Var, vz4 vz4Var) {
        r84 r84Var = r84.a;
        try {
            System.loadLibrary("datastore_shared_counter");
            return new pc3(new rk4(spaVar, new mc3(t03Var, (byte) 1), vz4Var), ip2.a(new ok1(r84Var, null, (byte) 3)), kf8Var, t03Var);
        } catch (SecurityException | UnsatisfiedLinkError unused) {
            return new pc3(new rk4(spaVar, pk4.c, vz4Var), ip2.a(new ok1(r84Var, null, (byte) 3)), kf8Var, t03Var);
        }
    }

    public static void b(File file) {
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            if (parentFile.exists() && !parentFile.isDirectory() && j36.a(parentFile.getName(), "firebaseSessions") && !parentFile.delete()) {
                wg.e(parentFile, "Failed to delete conflicting file: ");
            } else if (!parentFile.isDirectory()) {
                if (Build.VERSION.SDK_INT >= 26) {
                    try {
                        Files.createDirectories(parentFile.toPath(), new FileAttribute[0]);
                    } catch (Exception e) {
                        throw new IOException("Failed to create directory: " + parentFile, e);
                    }
                } else if (!parentFile.mkdirs() && !parentFile.isDirectory()) {
                    wg.e(parentFile, "Failed to create directory: ");
                }
            }
        }
    }
}
