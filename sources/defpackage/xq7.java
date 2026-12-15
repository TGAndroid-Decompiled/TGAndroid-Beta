package defpackage;

import j$.util.DesugarCollections;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import org.json.JSONArray;
import org.json.JSONObject;
public final class xq7 implements j73 {
    public final byte a;
    public final ArrayList b;

    public xq7(byte b) {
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
            if (j < ((k73) arrayList.get(0)).b) {
                return ((k73) arrayList.get(0)).b;
            }
            for (int i = 1; i < arrayList.size(); i++) {
                long j2 = ((k73) arrayList.get(i)).b;
                if (j < j2) {
                    long j3 = ((k73) arrayList.get(i - 1)).d;
                    if (j3 != -9223372036854775807L && j3 > j && j3 < j2) {
                        return j3;
                    }
                    return j2;
                }
            }
            long j4 = ((k73) n1f.b(arrayList)).d;
            if (j4 != -9223372036854775807L && j < j4) {
                return j4;
            }
            return Long.MIN_VALUE;
        }
        return Long.MIN_VALUE;
    }

    @Override
    public final boolean b(defpackage.k73 r10, long r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xq7.b(k73, long):boolean");
    }

    @Override
    public final zu5 c(long j) {
        int f = f(j);
        if (f == 0) {
            xu5 xu5Var = zu5.b;
            return ji9.e;
        }
        k73 k73Var = (k73) this.b.get(f - 1);
        long j2 = k73Var.d;
        if (j2 != -9223372036854775807L && j >= j2) {
            xu5 xu5Var2 = zu5.b;
            return ji9.e;
        }
        return k73Var.a;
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
                        pfc.e();
                        return;
                    }
                    try {
                        throw null;
                        break;
                    } catch (Exception e) {
                        cr7.d.log(Level.WARNING, "could not delete file ", (Throwable) e);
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
        if (arrayList.isEmpty() || j < ((k73) arrayList.get(0)).b) {
            return -9223372036854775807L;
        }
        for (int i = 1; i < arrayList.size(); i++) {
            long j2 = ((k73) arrayList.get(i)).b;
            int i2 = (j > j2 ? 1 : (j == j2 ? 0 : -1));
            if (i2 == 0) {
                return j2;
            }
            if (i2 < 0) {
                k73 k73Var = (k73) arrayList.get(i - 1);
                long j3 = k73Var.d;
                if (j3 != -9223372036854775807L && j3 <= j) {
                    return j3;
                }
                return k73Var.b;
            }
        }
        k73 k73Var2 = (k73) n1f.b(arrayList);
        long j4 = k73Var2.d;
        if (j4 != -9223372036854775807L && j >= j4) {
            return j4;
        }
        return k73Var2.b;
    }

    @Override
    public final void e(long j) {
        int f = f(j);
        if (f == 0) {
            return;
        }
        ArrayList arrayList = this.b;
        long j2 = ((k73) arrayList.get(f - 1)).d;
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
                if (j < ((k73) arrayList.get(i)).b) {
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

    public xq7(JSONArray jSONArray) {
        this.a = (byte) 1;
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null) {
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject optJSONObject = jSONArray.optJSONObject(i);
                if (optJSONObject != null) {
                    arrayList.add(new qx8(optJSONObject));
                }
            }
        }
        this.b = arrayList;
    }

    public xq7(ArrayList arrayList) {
        this.a = (byte) 4;
        this.b = arrayList;
    }
}
