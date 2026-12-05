package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
public final class vv5 {
    public final byte a;

    public vv5(byte b) {
        this.a = b;
    }

    public final w35 a(Context context, Looper looper, jg4 jg4Var, Object obj, d45 d45Var, e45 e45Var) {
        byte b = this.a;
        switch (b) {
            case 2:
                wra wraVar = (wra) obj;
                Object obj2 = jg4Var.f;
                Integer num = (Integer) jg4Var.h;
                Bundle bundle = new Bundle();
                bundle.putParcelable("com.google.android.gms.signin.internal.clientRequestedAccount", null);
                if (num != null) {
                    bundle.putInt("com.google.android.gms.common.internal.ClientSettings.sessionId", num.intValue());
                }
                bundle.putBoolean("com.google.android.gms.signin.internal.offlineAccessRequested", false);
                bundle.putBoolean("com.google.android.gms.signin.internal.idTokenRequested", false);
                bundle.putString("com.google.android.gms.signin.internal.serverClientId", null);
                bundle.putBoolean("com.google.android.gms.signin.internal.usePromptModeForAuthCode", true);
                bundle.putBoolean("com.google.android.gms.signin.internal.forceCodeForRefreshToken", false);
                bundle.putString("com.google.android.gms.signin.internal.hostedDomain", null);
                bundle.putString("com.google.android.gms.signin.internal.logSessionId", null);
                bundle.putBoolean("com.google.android.gms.signin.internal.waitForAccessTokenRefresh", false);
                return new ura(context, looper, jg4Var, bundle, d45Var, e45Var);
            case 3:
                obj.getClass();
                throw new ClassCastException();
            case 4:
            case 5:
            case 6:
            case 8:
            case 11:
            case 14:
            case 15:
            case 17:
            case 19:
            default:
                switch (b) {
                    case 0:
                        context.getClass();
                        looper.getClass();
                        jg4Var.getClass();
                        ((jo) obj).getClass();
                        return new w35(352, jg4Var, d45Var, e45Var, context, looper);
                    case 1:
                        context.getClass();
                        looper.getClass();
                        jg4Var.getClass();
                        ((jo) obj).getClass();
                        return new w35(429, jg4Var, d45Var, e45Var, context, looper);
                    case 2:
                    case 3:
                    case 7:
                    case 9:
                    case 10:
                    case 12:
                    case 13:
                    case 16:
                    case 18:
                    default:
                        throw new UnsupportedOperationException("buildClient must be implemented");
                    case 4:
                        jo joVar = (jo) obj;
                        return new w35(308, jg4Var, d45Var, e45Var, context, looper);
                    case 5:
                        jo joVar2 = (jo) obj;
                        return new w35(449, jg4Var, d45Var, e45Var, context, looper);
                    case 6:
                        return new ggd(context, looper, jg4Var, (urb) obj, d45Var, e45Var);
                    case 8:
                        ihd ihdVar = (ihd) obj;
                        return new pgd(jg4Var, d45Var, e45Var, context, looper);
                    case 11:
                        jo joVar3 = (jo) obj;
                        return new w35(126, jg4Var, d45Var, e45Var, context, looper);
                    case 14:
                        jo joVar4 = (jo) obj;
                        return new q0e(jg4Var, d45Var, e45Var, context, looper);
                    case 15:
                        jo joVar5 = (jo) obj;
                        return new w35(19, jg4Var, d45Var, e45Var, context, looper);
                    case 17:
                        jo joVar6 = (jo) obj;
                        return new w35(457, jg4Var, d45Var, e45Var, context, looper);
                    case 19:
                        context.getClass();
                        looper.getClass();
                        jg4Var.getClass();
                        ((jo) obj).getClass();
                        return new w35(380, jg4Var, d45Var, e45Var, context, looper);
                }
            case 7:
                return new wgd(context, looper, jg4Var, (vgd) obj, d45Var, e45Var);
            case 9:
                return new xgd(context, looper, jg4Var, (GoogleSignInOptions) obj, d45Var, e45Var);
            case 10:
                return new w35(40, jg4Var, d45Var, e45Var, context, looper);
            case 12:
                kwc kwcVar = (kwc) obj;
                if (kwcVar == null) {
                    kwcVar = new kwc(new c10());
                }
                return new tid(kwcVar.a, jg4Var, d45Var, e45Var, context, looper);
            case 13:
                he1 he1Var = (he1) obj;
                n4f.i(he1Var, "Setting the API options is required.");
                return new iuf(context, looper, jg4Var, he1Var.a, he1Var.c, he1Var.d, d45Var, e45Var);
            case 16:
                he1 he1Var2 = (he1) obj;
                n4f.i(he1Var2, "Setting the API options is required.");
                return new utf(context, looper, jg4Var, he1Var2.a, he1Var2.b, he1Var2.c, d45Var, e45Var);
            case 18:
                s4d s4dVar = (s4d) obj;
                return new hxe(jg4Var, d45Var, e45Var, context, looper);
            case 20:
                jo joVar7 = (jo) obj;
                return new w35(161, jg4Var, d45Var, e45Var, context, looper);
            case 21:
                jo joVar8 = (jo) obj;
                return new mjd(jg4Var, d45Var, e45Var, context, looper);
            case 22:
                jo joVar9 = (jo) obj;
                return new w35(148, jg4Var, d45Var, e45Var, context, looper);
        }
    }
}
