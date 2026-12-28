package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class x66 implements RequestDelegate {
    public final byte a;
    public final LaunchActivity b;
    public final int c;
    public final j66 d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;
    public final Object i;

    public x66(LaunchActivity launchActivity, j66 j66Var, int i, x2d x2dVar, lkd lkdVar, String str, String str2, String str3) {
        this.a = (byte) 0;
        this.b = launchActivity;
        this.d = j66Var;
        this.c = i;
        this.i = x2dVar;
        this.e = lkdVar;
        this.f = str;
        this.g = str2;
        this.h = str3;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.h;
        Object obj2 = this.g;
        Object obj3 = this.f;
        Object obj4 = this.e;
        Object obj5 = this.i;
        switch (b) {
            case 0:
                String str = LaunchActivity.I1;
                nm.h3(new ez1(this.b, this.d, tLObject, this.c, (x2d) obj5, (lkd) obj4, (String) obj3, (String) obj2, (String) obj, (byte) 2));
                return;
            case 1:
                int[] iArr = (int[]) obj5;
                lkd lkdVar = (lkd) obj4;
                String str2 = (String) obj3;
                String str3 = (String) obj2;
                String str4 = (String) obj;
                String str5 = LaunchActivity.I1;
                x2d x2dVar = (x2d) tLObject;
                LaunchActivity launchActivity = this.b;
                j66 j66Var = this.d;
                if (x2dVar != null) {
                    TLMethod<?> tLMethod = new TLMethod<>();
                    int i = this.c;
                    iArr[0] = ConnectionsManager.getInstance(i).sendRequest(tLMethod, new x66(launchActivity, j66Var, i, x2dVar, lkdVar, str2, str3, str4));
                    return;
                }
                nm.h3(new oz5(launchActivity, j66Var, tL_error, (byte) 9));
                return;
            default:
                String str6 = LaunchActivity.I1;
                nm.h3(new ez1(this.b, tLObject, (int[]) obj5, this.c, this.d, (Integer) obj4, (Integer) obj3, (Long) obj2, (Integer) obj, (byte) 3));
                return;
        }
    }

    public x66(LaunchActivity launchActivity, int[] iArr, int i, j66 j66Var, Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = launchActivity;
        this.i = iArr;
        this.c = i;
        this.d = j66Var;
        this.e = obj;
        this.f = obj2;
        this.g = obj3;
        this.h = obj4;
    }
}
