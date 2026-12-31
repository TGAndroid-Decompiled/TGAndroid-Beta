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
public abstract class zp4 {
    public static final lm6 a = new lm6(2);
    public static final m03 b = new m03((byte) 21);

    public static lq4 a(Context context, List list) {
        lq4 lq4Var;
        pdi.a("FontProvider.getFontFamilyResult");
        try {
            ArrayList arrayList = new ArrayList();
            int i = 0;
            while (true) {
                if (i < list.size()) {
                    aq4 aq4Var = (aq4) list.get(i);
                    ProviderInfo b2 = b(context.getPackageManager(), aq4Var, context.getResources());
                    if (b2 == null) {
                        lq4Var = new lq4();
                        break;
                    }
                    arrayList.add(c(context, aq4Var, b2.authority));
                    i++;
                } else {
                    lq4Var = new lq4(arrayList);
                    break;
                }
            }
            return lq4Var;
        } finally {
            Trace.endSection();
        }
    }

    public static ProviderInfo b(PackageManager packageManager, aq4 aq4Var, Resources resources) {
        m03 m03Var = b;
        lm6 lm6Var = a;
        pdi.a("FontProvider.getProvider");
        try {
            List list = aq4Var.d;
            String str = aq4Var.a;
            String str2 = aq4Var.b;
            if (list == null) {
                list = wxh.b(resources, 0);
            }
            ?? obj = new Object();
            obj.a = str;
            obj.b = str2;
            obj.c = list;
            ProviderInfo providerInfo = (ProviderInfo) lm6Var.a(obj);
            if (providerInfo == null) {
                providerInfo = packageManager.resolveContentProvider(str, 0);
                if (providerInfo != null) {
                    if (providerInfo.packageName.equals(str2)) {
                        Signature[] signatureArr = packageManager.getPackageInfo(providerInfo.packageName, 64).signatures;
                        ArrayList arrayList = new ArrayList();
                        for (Signature signature : signatureArr) {
                            arrayList.add(signature.toByteArray());
                        }
                        Collections.sort(arrayList, m03Var);
                        for (int i = 0; i < list.size(); i++) {
                            ArrayList arrayList2 = new ArrayList((Collection) list.get(i));
                            Collections.sort(arrayList2, m03Var);
                            if (arrayList.size() == arrayList2.size()) {
                                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                    if (!Arrays.equals((byte[]) arrayList.get(i2), (byte[]) arrayList2.get(i2))) {
                                        break;
                                    }
                                }
                                lm6Var.b(obj, providerInfo);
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

    public static mq4[] c(Context context, aq4 aq4Var, String str) {
        lh3 lh3Var;
        int i;
        int i2;
        Uri withAppendedId;
        int i3;
        boolean z;
        pdi.a("FontProvider.query");
        try {
            ArrayList arrayList = new ArrayList();
            Uri build = new Uri.Builder().scheme("content").authority(str).build();
            Uri build2 = new Uri.Builder().scheme("content").authority(str).appendPath("file").build();
            if (Build.VERSION.SDK_INT < 24) {
                lh3Var = new lh3(context, build);
            } else {
                ?? obj = new Object();
                obj.a = context.getContentResolver().acquireUnstableContentProviderClient(build);
                lh3Var = obj;
            }
            String[] strArr = {"_id", "file_id", "font_ttc_index", "font_variation_settings", "font_weight", "font_italic", "result_code"};
            pdi.a("ContentQueryWrapper.query");
            try {
                Cursor b0 = lh3Var.b0(build, strArr, new String[]{aq4Var.c});
                Trace.endSection();
                if (b0 != null && b0.getCount() > 0) {
                    int columnIndex = b0.getColumnIndex("result_code");
                    ArrayList arrayList2 = new ArrayList();
                    int columnIndex2 = b0.getColumnIndex("_id");
                    int columnIndex3 = b0.getColumnIndex("file_id");
                    int columnIndex4 = b0.getColumnIndex("font_ttc_index");
                    int columnIndex5 = b0.getColumnIndex("font_weight");
                    int columnIndex6 = b0.getColumnIndex("font_italic");
                    while (b0.moveToNext()) {
                        if (columnIndex != -1) {
                            i = b0.getInt(columnIndex);
                        } else {
                            i = 0;
                        }
                        if (columnIndex4 != -1) {
                            i2 = b0.getInt(columnIndex4);
                        } else {
                            i2 = 0;
                        }
                        ArrayList arrayList3 = arrayList2;
                        if (columnIndex3 == -1) {
                            withAppendedId = ContentUris.withAppendedId(build, b0.getLong(columnIndex2));
                        } else {
                            withAppendedId = ContentUris.withAppendedId(build2, b0.getLong(columnIndex3));
                        }
                        Uri uri = withAppendedId;
                        if (columnIndex5 != -1) {
                            i3 = b0.getInt(columnIndex5);
                        } else {
                            i3 = 400;
                        }
                        int i4 = i3;
                        if (columnIndex6 != -1 && b0.getInt(columnIndex6) == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        arrayList3.add(new mq4(uri, i2, i4, z, i));
                        arrayList2 = arrayList3;
                    }
                    arrayList = arrayList2;
                }
                if (b0 != null) {
                    b0.close();
                }
                lh3Var.close();
                return (mq4[]) arrayList.toArray(new mq4[0]);
            } finally {
            }
        } finally {
        }
    }
}
