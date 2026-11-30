package defpackage;

import android.content.ContentUris;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.Signature;
import android.content.res.Resources;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Trace;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
public abstract class wo4 {
    public static final sk6 a = new sk6(2);
    public static final p03 b = new p03((byte) 20);

    public static ip4 a(Context context, List list) {
        ip4 ip4Var;
        h5f.a("FontProvider.getFontFamilyResult");
        try {
            ArrayList arrayList = new ArrayList();
            int i = 0;
            while (true) {
                if (i < list.size()) {
                    xo4 xo4Var = (xo4) list.get(i);
                    ProviderInfo b2 = b(context.getPackageManager(), xo4Var, context.getResources());
                    if (b2 == null) {
                        ip4Var = new ip4();
                        break;
                    }
                    arrayList.add(c(context, xo4Var, b2.authority));
                    i++;
                } else {
                    ip4Var = new ip4(arrayList);
                    break;
                }
            }
            return ip4Var;
        } finally {
            Trace.endSection();
        }
    }

    public static ProviderInfo b(PackageManager packageManager, xo4 xo4Var, Resources resources) {
        p03 p03Var = b;
        sk6 sk6Var = a;
        h5f.a("FontProvider.getProvider");
        try {
            List list = xo4Var.d;
            String str = xo4Var.a;
            String str2 = xo4Var.b;
            if (list == null) {
                list = pre.b(resources, 0);
            }
            ?? obj = new Object();
            obj.a = str;
            obj.b = str2;
            obj.c = list;
            ProviderInfo providerInfo = (ProviderInfo) sk6Var.a(obj);
            if (providerInfo == null) {
                providerInfo = packageManager.resolveContentProvider(str, 0);
                if (providerInfo != null) {
                    if (providerInfo.packageName.equals(str2)) {
                        Signature[] signatureArr = packageManager.getPackageInfo(providerInfo.packageName, 64).signatures;
                        ArrayList arrayList = new ArrayList();
                        for (Signature signature : signatureArr) {
                            arrayList.add(signature.toByteArray());
                        }
                        Collections.sort(arrayList, p03Var);
                        for (int i = 0; i < list.size(); i++) {
                            ArrayList arrayList2 = new ArrayList((Collection) list.get(i));
                            Collections.sort(arrayList2, p03Var);
                            if (arrayList.size() == arrayList2.size()) {
                                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                    if (!Arrays.equals((byte[]) arrayList.get(i2), (byte[]) arrayList2.get(i2))) {
                                        break;
                                    }
                                }
                                sk6Var.b(obj, providerInfo);
                            }
                        }
                        Trace.endSection();
                        return null;
                    }
                    throw new PackageManager.NameNotFoundException("Found content provider " + str + ", but package was not " + str2);
                }
                throw new PackageManager.NameNotFoundException("No package found for authority: " + str);
            }
            return providerInfo;
        } finally {
            Trace.endSection();
        }
    }

    public static jp4[] c(Context context, xo4 xo4Var, String str) {
        uo4 yj3Var;
        int i;
        int i2;
        Uri withAppendedId;
        int i3;
        boolean z;
        h5f.a("FontProvider.query");
        try {
            ArrayList arrayList = new ArrayList();
            Uri build = new Uri.Builder().scheme("content").authority(str).build();
            Uri build2 = new Uri.Builder().scheme("content").authority(str).appendPath("file").build();
            if (Build.VERSION.SDK_INT < 24) {
                yj3Var = new bj4(context, build);
            } else {
                yj3Var = new yj3(context, build);
            }
            String[] strArr = {"_id", "file_id", "font_ttc_index", "font_variation_settings", "font_weight", "font_italic", "result_code"};
            h5f.a("ContentQueryWrapper.query");
            try {
                Cursor t = yj3Var.t(build, strArr, new String[]{xo4Var.c});
                Trace.endSection();
                if (t != null && t.getCount() > 0) {
                    int columnIndex = t.getColumnIndex("result_code");
                    ArrayList arrayList2 = new ArrayList();
                    int columnIndex2 = t.getColumnIndex("_id");
                    int columnIndex3 = t.getColumnIndex("file_id");
                    int columnIndex4 = t.getColumnIndex("font_ttc_index");
                    int columnIndex5 = t.getColumnIndex("font_weight");
                    int columnIndex6 = t.getColumnIndex("font_italic");
                    while (t.moveToNext()) {
                        if (columnIndex != -1) {
                            i = t.getInt(columnIndex);
                        } else {
                            i = 0;
                        }
                        if (columnIndex4 != -1) {
                            i2 = t.getInt(columnIndex4);
                        } else {
                            i2 = 0;
                        }
                        if (columnIndex3 == -1) {
                            withAppendedId = ContentUris.withAppendedId(build, t.getLong(columnIndex2));
                        } else {
                            withAppendedId = ContentUris.withAppendedId(build2, t.getLong(columnIndex3));
                        }
                        Uri uri = withAppendedId;
                        if (columnIndex5 != -1) {
                            i3 = t.getInt(columnIndex5);
                        } else {
                            i3 = 400;
                        }
                        if (columnIndex6 != -1 && t.getInt(columnIndex6) == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        arrayList2.add(new jp4(uri, i2, i3, z, i));
                    }
                    arrayList = arrayList2;
                }
                if (t != null) {
                    t.close();
                }
                yj3Var.close();
                return (jp4[]) arrayList.toArray(new jp4[0]);
            } finally {
            }
        } finally {
        }
    }
}
