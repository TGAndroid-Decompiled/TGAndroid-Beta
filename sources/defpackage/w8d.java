package defpackage;

import android.text.TextUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.SerializedData;
public final class w8d implements Runnable {
    public final byte a;
    public final gb4 b;

    public w8d(gb4 gb4Var, byte b) {
        this.a = b;
        this.b = gb4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final gb4 gb4Var = this.b;
        switch (b) {
            case 0:
                if (!gb4Var.c) {
                    gb4Var.c = true;
                    long currentTimeMillis = System.currentTimeMillis();
                    final ArrayList arrayList = new ArrayList();
                    for (z8d z8dVar : ((HashMap) gb4Var.d).values()) {
                        if (!TextUtils.isEmpty(z8dVar.b) && currentTimeMillis - z8dVar.a <= 604800000) {
                            arrayList.add(0, z8dVar);
                            if (arrayList.size() >= 100) {
                                Utilities.e.b(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        ArrayList arrayList2 = arrayList;
                                        gb4 gb4Var2 = gb4Var;
                                        switch (b2) {
                                            case 0:
                                                for (int i = 0; i < arrayList2.size(); i++) {
                                                    z8d z8dVar2 = (z8d) arrayList2.get(i);
                                                    ((HashMap) gb4Var2.d).put(z8dVar2.b, z8dVar2);
                                                }
                                                gb4Var2.a = true;
                                                gb4Var2.b = false;
                                                return;
                                            default:
                                                File file = new File(wf4.A(4), "webmetacache.dat");
                                                if (!file.exists()) {
                                                    try {
                                                        file.createNewFile();
                                                    } catch (Exception e) {
                                                        bg4.g(e, true);
                                                        gb4Var2.c = false;
                                                        return;
                                                    }
                                                }
                                                y8d y8dVar = new y8d();
                                                y8dVar.a.addAll(arrayList2);
                                                SerializedData serializedData = new SerializedData(y8dVar.getObjectSize());
                                                y8dVar.serializeToStream(serializedData);
                                                try {
                                                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                                                    fileOutputStream.write(serializedData.toByteArray());
                                                    fileOutputStream.close();
                                                } catch (Exception e2) {
                                                    bg4.g(e2, true);
                                                }
                                                bm.f3(new w8d(gb4Var2, (byte) 2));
                                                return;
                                        }
                                    }
                                });
                                return;
                            }
                        }
                    }
                    Utilities.e.b(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            ArrayList arrayList2 = arrayList;
                            gb4 gb4Var2 = gb4Var;
                            switch (b2) {
                                case 0:
                                    for (int i = 0; i < arrayList2.size(); i++) {
                                        z8d z8dVar2 = (z8d) arrayList2.get(i);
                                        ((HashMap) gb4Var2.d).put(z8dVar2.b, z8dVar2);
                                    }
                                    gb4Var2.a = true;
                                    gb4Var2.b = false;
                                    return;
                                default:
                                    File file = new File(wf4.A(4), "webmetacache.dat");
                                    if (!file.exists()) {
                                        try {
                                            file.createNewFile();
                                        } catch (Exception e) {
                                            bg4.g(e, true);
                                            gb4Var2.c = false;
                                            return;
                                        }
                                    }
                                    y8d y8dVar = new y8d();
                                    y8dVar.a.addAll(arrayList2);
                                    SerializedData serializedData = new SerializedData(y8dVar.getObjectSize());
                                    y8dVar.serializeToStream(serializedData);
                                    try {
                                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                                        fileOutputStream.write(serializedData.toByteArray());
                                        fileOutputStream.close();
                                    } catch (Exception e2) {
                                        bg4.g(e2, true);
                                    }
                                    bm.f3(new w8d(gb4Var2, (byte) 2));
                                    return;
                            }
                        }
                    });
                    return;
                }
                return;
            case 1:
                File file = new File(wf4.A(4), "webmetacache.dat");
                if (!file.exists()) {
                    gb4Var.a = true;
                    return;
                }
                final ArrayList arrayList2 = new ArrayList();
                try {
                    SerializedData serializedData = new SerializedData(file);
                    y8d y8dVar = new y8d();
                    y8dVar.readParams(serializedData, true);
                    arrayList2.addAll(y8dVar.a);
                } catch (Exception e) {
                    bg4.g(e, true);
                }
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        ArrayList arrayList22 = arrayList2;
                        gb4 gb4Var2 = gb4Var;
                        switch (b2) {
                            case 0:
                                for (int i = 0; i < arrayList22.size(); i++) {
                                    z8d z8dVar2 = (z8d) arrayList22.get(i);
                                    ((HashMap) gb4Var2.d).put(z8dVar2.b, z8dVar2);
                                }
                                gb4Var2.a = true;
                                gb4Var2.b = false;
                                return;
                            default:
                                File file2 = new File(wf4.A(4), "webmetacache.dat");
                                if (!file2.exists()) {
                                    try {
                                        file2.createNewFile();
                                    } catch (Exception e2) {
                                        bg4.g(e2, true);
                                        gb4Var2.c = false;
                                        return;
                                    }
                                }
                                y8d y8dVar2 = new y8d();
                                y8dVar2.a.addAll(arrayList22);
                                SerializedData serializedData2 = new SerializedData(y8dVar2.getObjectSize());
                                y8dVar2.serializeToStream(serializedData2);
                                try {
                                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                                    fileOutputStream.write(serializedData2.toByteArray());
                                    fileOutputStream.close();
                                } catch (Exception e22) {
                                    bg4.g(e22, true);
                                }
                                bm.f3(new w8d(gb4Var2, (byte) 2));
                                return;
                        }
                    }
                });
                return;
            default:
                gb4Var.c = false;
                return;
        }
    }
}
