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
public abstract class xq4 {
    public static final an6 a = new an6(2);
    public static final g23 b = new g23((byte) 20);

    public static jr4 a(Context context, List list) {
        jr4 jr4Var;
        caf.a("FontProvider.getFontFamilyResult");
        try {
            ArrayList arrayList = new ArrayList();
            int i = 0;
            while (true) {
                if (i < list.size()) {
                    yq4 yq4Var = (yq4) list.get(i);
                    ProviderInfo b2 = b(context.getPackageManager(), yq4Var, context.getResources());
                    if (b2 == null) {
                        jr4Var = new jr4();
                        break;
                    }
                    arrayList.add(c(context, yq4Var, b2.authority));
                    i++;
                } else {
                    jr4Var = new jr4(arrayList);
                    break;
                }
            }
            return jr4Var;
        } finally {
            Trace.endSection();
        }
    }

    public static ProviderInfo b(PackageManager packageManager, yq4 yq4Var, Resources resources) {
        g23 g23Var = b;
        an6 an6Var = a;
        caf.a("FontProvider.getProvider");
        try {
            List list = yq4Var.d;
            String str = yq4Var.a;
            String str2 = yq4Var.b;
            if (list == null) {
                list = qve.b(resources, 0);
            }
            ?? obj = new Object();
            obj.a = str;
            obj.b = str2;
            obj.c = list;
            ProviderInfo providerInfo = (ProviderInfo) an6Var.a(obj);
            if (providerInfo == null) {
                providerInfo = packageManager.resolveContentProvider(str, 0);
                if (providerInfo != null) {
                    if (providerInfo.packageName.equals(str2)) {
                        Signature[] signatureArr = packageManager.getPackageInfo(providerInfo.packageName, 64).signatures;
                        ArrayList arrayList = new ArrayList();
                        for (Signature signature : signatureArr) {
                            arrayList.add(signature.toByteArray());
                        }
                        Collections.sort(arrayList, g23Var);
                        for (int i = 0; i < list.size(); i++) {
                            ArrayList arrayList2 = new ArrayList((Collection) list.get(i));
                            Collections.sort(arrayList2, g23Var);
                            if (arrayList.size() == arrayList2.size()) {
                                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                    if (!Arrays.equals((byte[]) arrayList.get(i2), (byte[]) arrayList2.get(i2))) {
                                        break;
                                    }
                                }
                                an6Var.b(obj, providerInfo);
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

    public static kr4[] c(Context context, yq4 yq4Var, String str) {
        vq4 bu9Var;
        int i;
        int i2;
        Uri withAppendedId;
        int i3;
        boolean z;
        caf.a("FontProvider.query");
        try {
            ArrayList arrayList = new ArrayList();
            Uri build = new Uri.Builder().scheme("content").authority(str).build();
            Uri build2 = new Uri.Builder().scheme("content").authority(str).appendPath("file").build();
            if (Build.VERSION.SDK_INT < 24) {
                bu9Var = new ad3(context, build);
            } else {
                bu9Var = new bu9(context, build);
            }
            String[] strArr = {"_id", "file_id", "font_ttc_index", "font_variation_settings", "font_weight", "font_italic", "result_code"};
            caf.a("ContentQueryWrapper.query");
            try {
                Cursor z2 = bu9Var.z(build, strArr, new String[]{yq4Var.c});
                Trace.endSection();
                if (z2 != null && z2.getCount() > 0) {
                    int columnIndex = z2.getColumnIndex("result_code");
                    ArrayList arrayList2 = new ArrayList();
                    int columnIndex2 = z2.getColumnIndex("_id");
                    int columnIndex3 = z2.getColumnIndex("file_id");
                    int columnIndex4 = z2.getColumnIndex("font_ttc_index");
                    int columnIndex5 = z2.getColumnIndex("font_weight");
                    int columnIndex6 = z2.getColumnIndex("font_italic");
                    while (z2.moveToNext()) {
                        if (columnIndex != -1) {
                            i = z2.getInt(columnIndex);
                        } else {
                            i = 0;
                        }
                        if (columnIndex4 != -1) {
                            i2 = z2.getInt(columnIndex4);
                        } else {
                            i2 = 0;
                        }
                        if (columnIndex3 == -1) {
                            withAppendedId = ContentUris.withAppendedId(build, z2.getLong(columnIndex2));
                        } else {
                            withAppendedId = ContentUris.withAppendedId(build2, z2.getLong(columnIndex3));
                        }
                        Uri uri = withAppendedId;
                        if (columnIndex5 != -1) {
                            i3 = z2.getInt(columnIndex5);
                        } else {
                            i3 = 400;
                        }
                        if (columnIndex6 != -1 && z2.getInt(columnIndex6) == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        arrayList2.add(new kr4(uri, i2, i3, z, i));
                    }
                    arrayList = arrayList2;
                }
                if (z2 != null) {
                    z2.close();
                }
                bu9Var.close();
                return (kr4[]) arrayList.toArray(new kr4[0]);
            } finally {
            }
        } finally {
        }
    }
}
