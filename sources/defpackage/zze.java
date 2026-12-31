package defpackage;

import android.content.SharedPreferences;
import android.text.TextUtils;
import j$.time.Instant;
import j$.time.ZoneId;
import j$.time.format.TextStyle;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLMethod;
public final class zze {
    public static volatile zze[] e = new zze[4];
    public static final Object[] f = new Object[4];
    public final int a;
    public boolean b;
    public boolean c;
    public final ArrayList d = new ArrayList();

    static {
        for (int i = 0; i < 4; i++) {
            f[i] = new Object();
        }
    }

    public zze(int i) {
        this.a = i;
    }

    public static zze b(int i) {
        zze zzeVar;
        zze zzeVar2 = e[i];
        if (zzeVar2 == null) {
            synchronized (f[i]) {
                zzeVar = e[i];
                if (zzeVar == null) {
                    zze[] zzeVarArr = e;
                    zze zzeVar3 = new zze(i);
                    zzeVarArr[i] = zzeVar3;
                    zzeVar = zzeVar3;
                }
            }
            return zzeVar;
        }
        return zzeVar2;
    }

    public static String d(l1d l1dVar, boolean z) {
        if (l1dVar == null) {
            return null;
        }
        String str = l1dVar.name;
        if (z) {
            return str + ", " + f(l1dVar);
        }
        return str;
    }

    public static String f(l1d l1dVar) {
        String str;
        String str2;
        int i = l1dVar.utc_offset;
        if (i == 0) {
            return "GMT";
        }
        if (i < 0) {
            str = "-";
        } else {
            str = "+";
        }
        String concat = "GMT".concat(str);
        int abs = Math.abs(l1dVar.utc_offset) / 60;
        int i2 = abs / 60;
        int i3 = abs % 60;
        StringBuilder sb = new StringBuilder(concat);
        String str3 = "";
        if (i2 >= 10) {
            str2 = "";
        } else {
            str2 = "0";
        }
        sb.append(str2);
        sb.append(i2);
        StringBuilder sb2 = new StringBuilder(sb.toString().concat(":"));
        if (i3 < 10) {
            str3 = "0";
        }
        sb2.append(str3);
        sb2.append(i3);
        return sb2.toString();
    }

    public final l1d a(String str) {
        if (str != null) {
            g();
            int i = 0;
            while (true) {
                ArrayList arrayList = this.d;
                if (i < arrayList.size()) {
                    l1d l1dVar = (l1d) arrayList.get(i);
                    if (TextUtils.equals(l1dVar.id, str)) {
                        return l1dVar;
                    }
                    i++;
                } else {
                    return null;
                }
            }
        } else {
            return null;
        }
    }

    public final java.lang.String c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zze.c():java.lang.String");
    }

    public final String e(String str, boolean z) {
        String str2;
        l1d a = a(str);
        if (a != null) {
            return d(a, z);
        }
        ZoneId of = ZoneId.of(str);
        String str3 = "";
        if (of == null) {
            return "";
        }
        if (z) {
            String displayName = of.getRules().getOffset(Instant.now()).getDisplayName(TextStyle.FULL, rf6.D0().y);
            str2 = "GMT";
            if (displayName.length() != 1 || displayName.charAt(0) != 'Z') {
                str2 = "GMT".concat(displayName);
            }
        } else {
            str2 = null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(of.getId().replace("/", ", ").replace("_", " "));
        if (str2 != null) {
            str3 = ", ".concat(str2);
        }
        sb.append(str3);
        return sb.toString();
    }

    public final void g() {
        if (!this.b && !this.c) {
            this.b = true;
            int i = this.a;
            SharedPreferences sharedPreferences = gg7.w1(i).d4;
            skd skdVar = null;
            String string = sharedPreferences.getString("timezones", null);
            int i2 = 0;
            if (string != null) {
                SerializedData serializedData = new SerializedData(Utilities.w(string));
                skdVar = skd.a(serializedData, serializedData.readInt32(false), false);
            }
            ArrayList arrayList = this.d;
            arrayList.clear();
            if (skdVar != null) {
                arrayList.addAll(skdVar.timezones);
            }
            ws7.f(i).k(ws7.x3, new Object[0]);
            ?? tLMethod = new TLMethod();
            if (skdVar != null) {
                i2 = skdVar.hash;
            }
            tLMethod.hash = i2;
            ConnectionsManager.getInstance(i).sendRequest(tLMethod, new boa(this, sharedPreferences, (byte) 20));
        }
    }
}
