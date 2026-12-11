package defpackage;

import j$.util.DesugarCollections;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import org.json.JSONArray;
import org.json.JSONObject;
public final class xp7 implements v63 {
    public final byte a;
    public final ArrayList b;

    public xp7(byte b) {
        this.a = b;
        switch (b) {
            case 2:
                this.b = new ArrayList();
                return;
            case 3:
                this.b = new ArrayList();
                return;
            default:
                File file = new File(System.getProperty("java.io.tmpdir"));
                if (!file.exists()) {
                    file.mkdirs();
                }
                this.b = new ArrayList();
                return;
        }
    }

    @Override
    public final long a(long j) {
        ArrayList arrayList = this.b;
        if (!arrayList.isEmpty()) {
            if (j < ((w63) arrayList.get(0)).b) {
                return ((w63) arrayList.get(0)).b;
            }
            for (int i = 1; i < arrayList.size(); i++) {
                long j2 = ((w63) arrayList.get(i)).b;
                if (j < j2) {
                    long j3 = ((w63) arrayList.get(i - 1)).d;
                    if (j3 != -9223372036854775807L && j3 > j && j3 < j2) {
                        return j3;
                    }
                    return j2;
                }
            }
            long j4 = ((w63) eze.b(arrayList)).d;
            if (j4 != -9223372036854775807L && j < j4) {
                return j4;
            }
            return Long.MIN_VALUE;
        }
        return Long.MIN_VALUE;
    }

    @Override
    public final boolean b(defpackage.w63 r10, long r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xp7.b(w63, long):boolean");
    }

    @Override
    public final bu5 c(long j) {
        int f = f(j);
        if (f == 0) {
            zt5 zt5Var = bu5.b;
            return dh9.e;
        }
        w63 w63Var = (w63) this.b.get(f - 1);
        long j2 = w63Var.d;
        if (j2 != -9223372036854775807L && j >= j2) {
            zt5 zt5Var2 = bu5.b;
            return dh9.e;
        }
        return w63Var.a;
    }

    @Override
    public final void clear() {
        byte b = this.a;
        ArrayList arrayList = this.b;
        switch (b) {
            case 0:
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    if (obj != null) {
                        odc.d();
                        return;
                    }
                    try {
                        throw null;
                        break;
                    } catch (Exception e) {
                        cq7.d.log(Level.WARNING, "could not delete file ", (Throwable) e);
                    }
                }
                arrayList.clear();
                return;
            default:
                arrayList.clear();
                return;
        }
    }

    @Override
    public final long d(long j) {
        ArrayList arrayList = this.b;
        if (arrayList.isEmpty() || j < ((w63) arrayList.get(0)).b) {
            return -9223372036854775807L;
        }
        for (int i = 1; i < arrayList.size(); i++) {
            long j2 = ((w63) arrayList.get(i)).b;
            int i2 = (j > j2 ? 1 : (j == j2 ? 0 : -1));
            if (i2 == 0) {
                return j2;
            }
            if (i2 < 0) {
                w63 w63Var = (w63) arrayList.get(i - 1);
                long j3 = w63Var.d;
                if (j3 != -9223372036854775807L && j3 <= j) {
                    return j3;
                }
                return w63Var.b;
            }
        }
        w63 w63Var2 = (w63) eze.b(arrayList);
        long j4 = w63Var2.d;
        if (j4 != -9223372036854775807L && j >= j4) {
            return j4;
        }
        return w63Var2.b;
    }

    @Override
    public final void e(long j) {
        int f = f(j);
        if (f == 0) {
            return;
        }
        ArrayList arrayList = this.b;
        long j2 = ((w63) arrayList.get(f - 1)).d;
        if (j2 == -9223372036854775807L || j2 >= j) {
            f--;
        }
        arrayList.subList(0, f).clear();
    }

    public final int f(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                if (j < ((w63) arrayList.get(i)).b) {
                    return i;
                }
                i++;
            } else {
                return arrayList.size();
            }
        }
    }

    public final synchronized List g() {
        return DesugarCollections.unmodifiableList(new ArrayList(this.b));
    }

    public xp7(JSONArray jSONArray) {
        this.a = (byte) 1;
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null) {
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject optJSONObject = jSONArray.optJSONObject(i);
                if (optJSONObject != null) {
                    arrayList.add(new mw8(optJSONObject));
                }
            }
        }
        this.b = arrayList;
    }
}
