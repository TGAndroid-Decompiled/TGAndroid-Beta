package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class vv0 implements RequestDelegate {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public vv0(v61 v61Var, dz0[] dz0VarArr, int i, TLObject tLObject, String str) {
        this.a = (byte) 12;
        this.c = v61Var;
        this.e = dz0VarArr;
        this.b = i;
        this.f = tLObject;
        this.d = str;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.e;
        Object obj3 = this.f;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                nm.h3(new bv((hx0) obj4, (String) obj, tLObject, tL_error, this.b, (cx0) obj2, (ex0) obj3));
                return;
            case 1:
                nm.h3(new pg(tLObject, this.b, (ze) obj4, (Context) obj, (wie) obj2, (zi5) obj3));
                return;
            case 2:
                nm.h3(new pg((ne2) obj4, this.b, tLObject, (hu0) obj, (ArrayList) obj2, (HashSet) obj3, (byte) 5));
                return;
            case 3:
                nm.h3(new bv(tL_error, tLObject, (ArrayList) obj4, this.b, (AtomicInteger) obj, (ArrayList) obj2, (up1) obj3));
                return;
            case 4:
                nm.h3(new bv((ze) obj4, (d21) obj, tLObject, this.b, (Activity) obj2, (k4c) obj3, tL_error));
                return;
            case 5:
                String str = LaunchActivity.I1;
                nm.h3(new bv((LaunchActivity) obj4, tLObject, (d21) obj2, tL_error, (gj7) obj3, this.b, (String) obj, (byte) 10));
                return;
            case 6:
                String str2 = LaunchActivity.I1;
                nm.h3(new bv((LaunchActivity) obj4, tL_error, tLObject, (r4c) obj2, (j66) obj3, this.b, (String) obj));
                return;
            case 7:
                String str3 = LaunchActivity.I1;
                nm.h3(new bv((LaunchActivity) obj4, tL_error, tLObject, this.b, (ze) obj2, (j66) obj3, (String) obj));
                return;
            case 8:
                nm.h3(new bv((t77) obj4, this.b, (ArrayList) obj, (xo6) obj2, tL_error, tLObject, (gj7) obj3));
                return;
            case 9:
                nm.h3(new pg(tLObject, this.b, (TLRPC.PhotoSize) obj4, (TLRPC.PhotoSize) obj, (cu1) obj2, (jr5) obj3, (byte) 9));
                return;
            case 10:
                nm.h3(new pg((ir8) obj4, (Integer[]) obj, this.b, tLObject, (ArrayList) obj2, (pjc) obj3, (byte) 10));
                return;
            case 11:
                nm.h3(new pg((v61) obj4, tLObject, (dz0[]) obj, (wie) obj2, this.b, (qvd) obj3));
                return;
            case 12:
                nm.h3(new qd7((v61) obj4, (dz0[]) obj2, this.b, (TLObject) obj3, (String) obj, (byte) 29));
                return;
            case 13:
                nm.h3(new bv((ze) obj4, tLObject, this.b, (TLRPC.Document) obj, tL_error, this.e, (q9e) obj3));
                return;
            default:
                nm.h3(new pg((cgb) obj4, tLObject, this.d, (ArrayList) obj2, (boolean[]) obj3, this.b));
                return;
        }
    }

    public vv0(int i, Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public vv0(v61 v61Var, dz0[] dz0VarArr, wie wieVar, int i, qvd qvdVar) {
        this.a = (byte) 11;
        this.c = v61Var;
        this.d = dz0VarArr;
        this.e = wieVar;
        this.b = i;
        this.f = qvdVar;
    }

    public vv0(cgb cgbVar, Object obj, ArrayList arrayList, boolean[] zArr, int i) {
        this.a = (byte) 14;
        this.c = cgbVar;
        this.d = obj;
        this.e = arrayList;
        this.f = zArr;
        this.b = i;
    }

    public vv0(KeyEvent.Callback callback, Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = callback;
        this.d = obj;
        this.b = i;
        this.e = obj2;
        this.f = obj3;
    }

    public vv0(Object obj, int i, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public vv0(LaunchActivity launchActivity, int i, ze zeVar, j66 j66Var, String str) {
        this.a = (byte) 7;
        this.c = launchActivity;
        this.b = i;
        this.e = zeVar;
        this.f = j66Var;
        this.d = str;
    }

    public vv0(LaunchActivity launchActivity, Object obj, Object obj2, int i, String str, byte b) {
        this.a = b;
        this.c = launchActivity;
        this.e = obj;
        this.f = obj2;
        this.b = i;
        this.d = str;
    }
}
