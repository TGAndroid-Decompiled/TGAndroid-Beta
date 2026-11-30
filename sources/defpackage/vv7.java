package defpackage;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.ArrayList;
public abstract class vv7 {
    public static final j94[] a = new j94[0];
    public static final j94 b;
    public static final j94 c;
    public static final lgd d;

    static {
        j94 j94Var = new j94("vision.barcode", 1L);
        j94 j94Var2 = new j94("vision.custom.ica", 1L);
        j94 j94Var3 = new j94("vision.face", 1L);
        j94 j94Var4 = new j94("vision.ica", 1L);
        j94 j94Var5 = new j94("vision.ocr", 1L);
        j94 j94Var6 = new j94("mlkit.langid", 1L);
        b = j94Var6;
        j94 j94Var7 = new j94("mlkit.nlclassifier", 1L);
        j94 j94Var8 = new j94("tflite_dynamite", 1L);
        j94 j94Var9 = new j94("mlkit.barcode.ui", 1L);
        j94 j94Var10 = new j94("mlkit.smartreply", 1L);
        c = new j94("mlkit.segmentation.subject", 1L);
        kp kpVar = new kp((byte) 18);
        kpVar.C("barcode", j94Var);
        kpVar.C("custom_ica", j94Var2);
        kpVar.C("face", j94Var3);
        kpVar.C("ica", j94Var4);
        kpVar.C("ocr", j94Var5);
        kpVar.C("langid", j94Var6);
        kpVar.C("nlclassifier", j94Var7);
        kpVar.C("tflite_dynamite", j94Var8);
        kpVar.C("barcode_ui", j94Var9);
        kpVar.C("smart_reply", j94Var10);
        led ledVar = (led) kpVar.d;
        if (ledVar == null) {
            lgd c2 = lgd.c(kpVar.b, (Object[]) kpVar.c, kpVar);
            led ledVar2 = (led) kpVar.d;
            if (ledVar2 == null) {
                d = c2;
                kp kpVar2 = new kp((byte) 18);
                kpVar2.C("com.google.android.gms.vision.barcode", j94Var);
                kpVar2.C("com.google.android.gms.vision.custom.ica", j94Var2);
                kpVar2.C("com.google.android.gms.vision.face", j94Var3);
                kpVar2.C("com.google.android.gms.vision.ica", j94Var4);
                kpVar2.C("com.google.android.gms.vision.ocr", j94Var5);
                kpVar2.C("com.google.android.gms.mlkit.langid", j94Var6);
                kpVar2.C("com.google.android.gms.mlkit.nlclassifier", j94Var7);
                kpVar2.C("com.google.android.gms.tflite_dynamite", j94Var8);
                kpVar2.C("com.google.android.gms.mlkit_smartreply", j94Var10);
                led ledVar3 = (led) kpVar2.d;
                if (ledVar3 == null) {
                    lgd.c(kpVar2.b, (Object[]) kpVar2.c, kpVar2);
                    led ledVar4 = (led) kpVar2.d;
                    if (ledVar4 == null) {
                        return;
                    }
                    throw ledVar4.a();
                }
                throw ledVar3.a();
            }
            throw ledVar2.a();
        }
        throw ledVar.a();
    }

    public static void a(Context context) {
        rdd rddVar = hed.n;
        Object[] objArr = {"ica"};
        y6f.a(1, objArr);
        rfd rfdVar = new rfd(1, objArr);
        g15.b.getClass();
        if (z15.a(context) >= 221500000) {
            int i = rfdVar.s;
            j94[] j94VarArr = new j94[i];
            for (int i2 = 0; i2 < i; i2++) {
                j94 j94Var = (j94) d.get(rfdVar.get(i2));
                vye.h(j94Var);
                j94VarArr[i2] = j94Var;
            }
            b(context, j94VarArr);
            return;
        }
        Intent intent = new Intent();
        intent.setClassName("com.google.android.gms", "com.google.android.gms.vision.DependencyBroadcastReceiverProxy");
        intent.setAction("com.google.android.gms.vision.DEPENDENCY");
        intent.putExtra("com.google.android.gms.vision.DEPENDENCIES", TextUtils.join(",", rfdVar));
        intent.putExtra("requester_app_package", context.getApplicationInfo().packageName);
        context.sendBroadcast(intent);
    }

    public static void b(Context context, j94[] j94VarArr) {
        Task e;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new rcf(j94VarArr, (byte) 0));
        vye.a("APIs must not be empty.", !arrayList.isEmpty());
        e15 e15Var = new e15(context, mb4.p, vn.g, d15.c);
        eo b2 = eo.b(arrayList, true);
        if (b2.a.isEmpty()) {
            e = Tasks.forResult(new fi7(0, false));
        } else {
            lmb b3 = mmb.b();
            b3.c = new j94[]{kld.a};
            b3.b = true;
            b3.d = (char) 27304;
            b3.a = new z9b(e15Var, b2, (byte) 11);
            e = e15Var.e(0, b3.a());
        }
        e.addOnFailureListener(new pcd((byte) 4));
    }
}
