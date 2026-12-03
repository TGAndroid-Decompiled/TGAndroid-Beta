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
    public static final fkd d;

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
        xp xpVar = new xp((byte) 17);
        xpVar.C("barcode", bb4Var);
        xpVar.C("custom_ica", bb4Var2);
        xpVar.C("face", bb4Var3);
        xpVar.C("ica", bb4Var4);
        xpVar.C("ocr", bb4Var5);
        xpVar.C("langid", bb4Var6);
        xpVar.C("nlclassifier", bb4Var7);
        xpVar.C("tflite_dynamite", bb4Var8);
        xpVar.C("barcode_ui", bb4Var9);
        xpVar.C("smart_reply", bb4Var10);
        fid fidVar = (fid) xpVar.d;
        if (fidVar == null) {
            fkd c2 = fkd.c(xpVar.b, (Object[]) xpVar.c, xpVar);
            fid fidVar2 = (fid) xpVar.d;
            if (fidVar2 == null) {
                d = c2;
                xp xpVar2 = new xp((byte) 17);
                xpVar2.C("com.google.android.gms.vision.barcode", bb4Var);
                xpVar2.C("com.google.android.gms.vision.custom.ica", bb4Var2);
                xpVar2.C("com.google.android.gms.vision.face", bb4Var3);
                xpVar2.C("com.google.android.gms.vision.ica", bb4Var4);
                xpVar2.C("com.google.android.gms.vision.ocr", bb4Var5);
                xpVar2.C("com.google.android.gms.mlkit.langid", bb4Var6);
                xpVar2.C("com.google.android.gms.mlkit.nlclassifier", bb4Var7);
                xpVar2.C("com.google.android.gms.tflite_dynamite", bb4Var8);
                xpVar2.C("com.google.android.gms.mlkit_smartreply", bb4Var10);
                fid fidVar3 = (fid) xpVar2.d;
                if (fidVar3 == null) {
                    fkd.c(xpVar2.b, (Object[]) xpVar2.c, xpVar2);
                    fid fidVar4 = (fid) xpVar2.d;
                    if (fidVar4 == null) {
                        return;
                    }
                    throw fidVar4.a();
                }
                throw fidVar3.a();
            }
            throw fidVar2.a();
        }
        throw fidVar.a();
    }

    public static void a(Context context) {
        lhd lhdVar = bid.n;
        Object[] objArr = {"ica"};
        waf.a(1, objArr);
        ljd ljdVar = new ljd(1, objArr);
        u35.b.getClass();
        if (n45.a(context) >= 221500000) {
            int i = ljdVar.s;
            bb4[] bb4VarArr = new bb4[i];
            for (int i2 = 0; i2 < i; i2++) {
                bb4 bb4Var = (bb4) d.get(ljdVar.get(i2));
                u2f.h(bb4Var);
                bb4VarArr[i2] = bb4Var;
            }
            b(context, bb4VarArr);
            return;
        }
        Intent intent = new Intent();
        intent.setClassName("com.google.android.gms", "com.google.android.gms.vision.DependencyBroadcastReceiverProxy");
        intent.setAction("com.google.android.gms.vision.DEPENDENCY");
        intent.putExtra("com.google.android.gms.vision.DEPENDENCIES", TextUtils.join(",", ljdVar));
        intent.putExtra("requester_app_package", context.getApplicationInfo().packageName);
        context.sendBroadcast(intent);
    }

    public static void b(Context context, bb4[] bb4VarArr) {
        Task e;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new lgf(bb4VarArr, (byte) 0));
        u2f.a("APIs must not be empty.", !arrayList.isEmpty());
        s35 s35Var = new s35(context, jd4.p, ko.g, r35.c);
        so b2 = so.b(arrayList, true);
        if (b2.a.isEmpty()) {
            e = Tasks.forResult(new cl7(0, false));
        } else {
            tpb b3 = upb.b();
            b3.c = new bb4[]{lpd.a};
            b3.b = true;
            b3.d = (char) 27304;
            b3.a = new jpb(s35Var, b2, false, (byte) 8);
            e = s35Var.e(0, b3.a());
        }
        e.addOnFailureListener(new jgd((byte) 4));
    }
}
