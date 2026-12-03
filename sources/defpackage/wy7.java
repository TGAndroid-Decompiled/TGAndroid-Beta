package defpackage;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.ArrayList;
public abstract class wy7 {
    public static final ab4[] a = new ab4[0];
    public static final ab4 b;
    public static final ab4 c;
    public static final fkd d;

    static {
        ab4 ab4Var = new ab4("vision.barcode", 1L);
        ab4 ab4Var2 = new ab4("vision.custom.ica", 1L);
        ab4 ab4Var3 = new ab4("vision.face", 1L);
        ab4 ab4Var4 = new ab4("vision.ica", 1L);
        ab4 ab4Var5 = new ab4("vision.ocr", 1L);
        ab4 ab4Var6 = new ab4("mlkit.langid", 1L);
        b = ab4Var6;
        ab4 ab4Var7 = new ab4("mlkit.nlclassifier", 1L);
        ab4 ab4Var8 = new ab4("tflite_dynamite", 1L);
        ab4 ab4Var9 = new ab4("mlkit.barcode.ui", 1L);
        ab4 ab4Var10 = new ab4("mlkit.smartreply", 1L);
        c = new ab4("mlkit.segmentation.subject", 1L);
        wp wpVar = new wp((byte) 17);
        wpVar.C("barcode", ab4Var);
        wpVar.C("custom_ica", ab4Var2);
        wpVar.C("face", ab4Var3);
        wpVar.C("ica", ab4Var4);
        wpVar.C("ocr", ab4Var5);
        wpVar.C("langid", ab4Var6);
        wpVar.C("nlclassifier", ab4Var7);
        wpVar.C("tflite_dynamite", ab4Var8);
        wpVar.C("barcode_ui", ab4Var9);
        wpVar.C("smart_reply", ab4Var10);
        fid fidVar = (fid) wpVar.d;
        if (fidVar == null) {
            fkd c2 = fkd.c(wpVar.b, (Object[]) wpVar.c, wpVar);
            fid fidVar2 = (fid) wpVar.d;
            if (fidVar2 == null) {
                d = c2;
                wp wpVar2 = new wp((byte) 17);
                wpVar2.C("com.google.android.gms.vision.barcode", ab4Var);
                wpVar2.C("com.google.android.gms.vision.custom.ica", ab4Var2);
                wpVar2.C("com.google.android.gms.vision.face", ab4Var3);
                wpVar2.C("com.google.android.gms.vision.ica", ab4Var4);
                wpVar2.C("com.google.android.gms.vision.ocr", ab4Var5);
                wpVar2.C("com.google.android.gms.mlkit.langid", ab4Var6);
                wpVar2.C("com.google.android.gms.mlkit.nlclassifier", ab4Var7);
                wpVar2.C("com.google.android.gms.tflite_dynamite", ab4Var8);
                wpVar2.C("com.google.android.gms.mlkit_smartreply", ab4Var10);
                fid fidVar3 = (fid) wpVar2.d;
                if (fidVar3 == null) {
                    fkd.c(wpVar2.b, (Object[]) wpVar2.c, wpVar2);
                    fid fidVar4 = (fid) wpVar2.d;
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
        s35.b.getClass();
        if (l45.a(context) >= 221500000) {
            int i = ljdVar.s;
            ab4[] ab4VarArr = new ab4[i];
            for (int i2 = 0; i2 < i; i2++) {
                ab4 ab4Var = (ab4) d.get(ljdVar.get(i2));
                u2f.h(ab4Var);
                ab4VarArr[i2] = ab4Var;
            }
            b(context, ab4VarArr);
            return;
        }
        Intent intent = new Intent();
        intent.setClassName("com.google.android.gms", "com.google.android.gms.vision.DependencyBroadcastReceiverProxy");
        intent.setAction("com.google.android.gms.vision.DEPENDENCY");
        intent.putExtra("com.google.android.gms.vision.DEPENDENCIES", TextUtils.join(",", ljdVar));
        intent.putExtra("requester_app_package", context.getApplicationInfo().packageName);
        context.sendBroadcast(intent);
    }

    public static void b(Context context, ab4[] ab4VarArr) {
        Task e;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new lgf(ab4VarArr, (byte) 0));
        u2f.a("APIs must not be empty.", !arrayList.isEmpty());
        q35 q35Var = new q35(context, id4.p, jo.g, p35.c);
        ro b2 = ro.b(arrayList, true);
        if (b2.a.isEmpty()) {
            e = Tasks.forResult(new bl7(0, false));
        } else {
            spb b3 = tpb.b();
            b3.c = new ab4[]{lpd.a};
            b3.b = true;
            b3.d = (char) 27304;
            b3.a = new ipb(q35Var, b2, false, (byte) 8);
            e = q35Var.e(0, b3.a());
        }
        e.addOnFailureListener(new jgd((byte) 4));
    }
}
