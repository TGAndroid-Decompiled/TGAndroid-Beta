package defpackage;

import android.os.Environment;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.FilesMigrationService;
import org.telegram.messenger.a;
public final class yg4 extends Thread {
    public final byte a = 1;
    public final Object b;

    public yg4(nta ntaVar) {
        super("ExoPlayer:SimpleDecoder");
        this.b = ntaVar;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                FilesMigrationService filesMigrationService = (FilesMigrationService) this.b;
                File externalStorageDirectory = Environment.getExternalStorageDirectory();
                if (!TextUtils.isEmpty(fma.d0)) {
                    ArrayList e1 = ul.e1();
                    int size = e1.size();
                    int i = 0;
                    while (true) {
                        if (i < size) {
                            File file = (File) e1.get(i);
                            if (file.getAbsolutePath().startsWith(fma.d0)) {
                                externalStorageDirectory = file;
                            } else {
                                i++;
                            }
                        }
                    }
                }
                File file2 = new File(a.b.getExternalFilesDir(null), "Telegram");
                File file3 = new File(externalStorageDirectory, "Telegram");
                filesMigrationService.a = FilesMigrationService.b(file3);
                long currentTimeMillis = System.currentTimeMillis();
                if (file3.canRead() && file3.canWrite()) {
                    filesMigrationService.c(file3, file2);
                }
                if4.b("move time = " + (System.currentTimeMillis() - currentTimeMillis));
                a.b.getSharedPreferences("systemConfig", 0).edit().putBoolean("migration_to_scoped_storage_finished", true).apply();
                ul.e3(new dy3(this, (byte) 22));
                return;
            default:
                do {
                    try {
                    } catch (InterruptedException e) {
                        dma.k(e);
                        return;
                    }
                } while (((nta) this.b).j());
                return;
        }
    }

    public yg4(FilesMigrationService filesMigrationService) {
        this.b = filesMigrationService;
    }
}
