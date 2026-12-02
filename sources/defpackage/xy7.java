package defpackage;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.ArrayList;
public abstract class xy7 {
    public static final bb4[] a = new bb4[0];
    public static final bb4 b;
    public static final bb4 c;
    public static final gkd d;

    static {
        bb4 bb4Var = new bb4("vision.barcode", 1L);
        bb4 bb4Var2 = new bb4("vision.custom.ica", 1L);
        bb4 bb4Var3 = new bb4("vision.face", 1L);
        bb4 bb4Var4 = new bb4("vision.ica", 1L);
        bb4 bb4Var5 = new bb4("vision.ocr", 1L);
        bb4 bb4Var6 = new bb4("mlkit.langid", 1L);
        b = bb4Var6;
        bb4 bb4Var7 = new bb4("mlkit.nlclassifier", 1L);
        bb4 bb4Var8 = new bb4("tflite_dynamite", 1L);
        bb4 bb4Var9 = new bb4("mlkit.barcode.ui", 1L);
        bb4 bb4Var10 = new bb4("mlkit.smartreply", 1L);
        c = new bb4("mlkit.segmentation.subject", 1L);
        wp wpVar = new wp((byte) 17);
        wpVar.C("barcode", bb4Var);
        wpVar.C("custom_ica", bb4Var2);
        wpVar.C("face", bb4Var3);
        wpVar.C("ica", bb4Var4);
        wpVar.C("ocr", bb4Var5);
        wpVar.C("langid", bb4Var6);
        wpVar.C("nlclassifier", bb4Var7);
        wpVar.C("tflite_dynamite", bb4Var8);
        wpVar.C("barcode_ui", bb4Var9);
        wpVar.C("smart_reply", bb4Var10);
        gid gidVar = (gid) wpVar.d;
        if (gidVar == null) {
            gkd c2 = gkd.c(wpVar.b, (Object[]) wpVar.c, wpVar);
            gid gidVar2 = (gid) wpVar.d;
            if (gidVar2 == null) {
                d = c2;
                wp wpVar2 = new wp((byte) 17);
                wpVar2.C("com.google.android.gms.vision.barcode", bb4Var);
                wpVar2.C("com.google.android.gms.vision.custom.ica", bb4Var2);
                wpVar2.C("com.google.android.gms.vision.face", bb4Var3);
                wpVar2.C("com.google.android.gms.vision.ica", bb4Var4);
                wpVar2.C("com.google.android.gms.vision.ocr", bb4Var5);
                wpVar2.C("com.google.android.gms.mlkit.langid", bb4Var6);
                wpVar2.C("com.google.android.gms.mlkit.nlclassifier", bb4Var7);
                wpVar2.C("com.google.android.gms.tflite_dynamite", bb4Var8);
                wpVar2.C("com.google.android.gms.mlkit_smartreply", bb4Var10);
                gid gidVar3 = (gid) wpVar2.d;
                if (gidVar3 == null) {
                    gkd.c(wpVar2.b, (Object[]) wpVar2.c, wpVar2);
                    gid gidVar4 = (gid) wpVar2.d;
                    if (gidVar4 == null) {
                        return;
                    }
                    throw gidVar4.a();
                }
                throw gidVar3.a();
            }
            throw gidVar2.a();
        }
        throw gidVar.a();
    }

    public static void a(Context context) {
        mhd mhdVar = cid.n;
        Object[] objArr = {"ica"};
        xaf.a(1, objArr);
        mjd mjdVar = new mjd(1, objArr);
        t35.b.getClass();
        if (m45.a(context) >= 221500000) {
            int i = mjdVar.s;
            bb4[] bb4VarArr = new bb4[i];
            for (int i2 = 0; i2 < i; i2++) {
                bb4 bb4Var = (bb4) d.get(mjdVar.get(i2));
                v2f.h(bb4Var);
                bb4VarArr[i2] = bb4Var;
            }
            b(context, bb4VarArr);
            return;
        }
        Intent intent = new Intent();
        intent.setClassName("com.google.android.gms", "com.google.android.gms.vision.DependencyBroadcastReceiverProxy");
        intent.setAction("com.google.android.gms.vision.DEPENDENCY");
        intent.putExtra("com.google.android.gms.vision.DEPENDENCIES", TextUtils.join(",", mjdVar));
        intent.putExtra("requester_app_package", context.getApplicationInfo().packageName);
        context.sendBroadcast(intent);
    }

    public static void b(Context context, bb4[] bb4VarArr) {
        Task e;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new mgf(bb4VarArr, (byte) 0));
        v2f.a("APIs must not be empty.", !arrayList.isEmpty());
        r35 r35Var = new r35(context, jd4.p, jo.g, q35.c);
        ro b2 = ro.b(arrayList, true);
        if (b2.a.isEmpty()) {
            e = Tasks.forResult(new cl7(0, false));
        } else {
            tpb b3 = upb.b();
            b3.c = new bb4[]{mpd.a};
            b3.b = true;
            b3.d = (char) 27304;
            b3.a = new jpb(r35Var, b2, false, (byte) 8);
            e = r35Var.e(0, b3.a());
        }
        e.addOnFailureListener(new kgd((byte) 4));
    }
}
