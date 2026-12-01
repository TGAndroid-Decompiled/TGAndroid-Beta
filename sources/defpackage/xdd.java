package defpackage;

import android.content.Context;
import android.os.Binder;
import android.os.Parcel;
import android.text.TextUtils;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.RevocationBoundService;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.TaskCompletionSource;
import org.json.JSONException;
public final class xdd extends m9d {
    public final byte b = 1;
    public final Object c;

    public xdd(RevocationBoundService revocationBoundService) {
        super("com.google.android.gms.auth.api.signin.internal.IRevocationService", (byte) 2);
        this.c = revocationBoundService;
    }

    public final void T() {
        if (u7f.a((RevocationBoundService) this.c, Binder.getCallingUid())) {
            return;
        }
        throw new SecurityException(of4.o(Binder.getCallingUid(), "Calling UID ", " is not Google Play services."));
    }

    @Override
    public final boolean c(int i, Parcel parcel, Parcel parcel2) {
        boolean z;
        BasePendingResult basePendingResult;
        String e;
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                if (i != 1) {
                    return false;
                }
                fed.b(parcel);
                q5f.a((Status) fed.a(parcel, Status.CREATOR), (th0) fed.a(parcel, th0.CREATOR), (TaskCompletionSource) obj);
                return true;
            default:
                RevocationBoundService revocationBoundService = (RevocationBoundService) obj;
                if (i != 1) {
                    if (i != 2) {
                        return false;
                    }
                    T();
                    red.c1(revocationBoundService).d1();
                } else {
                    T();
                    bab a = bab.a(revocationBoundService);
                    GoogleSignInAccount b2 = a.b();
                    GoogleSignInOptions googleSignInOptions = GoogleSignInOptions.w;
                    if (b2 != null) {
                        String e2 = a.e("defaultGoogleSignInAccount");
                        if (!TextUtils.isEmpty(e2) && (e = a.e(bab.f("googleSignInOptions", e2))) != null) {
                            try {
                                googleSignInOptions = GoogleSignInOptions.b(e);
                            } catch (JSONException unused) {
                            }
                        }
                        googleSignInOptions = null;
                    }
                    oc4 a2 = ste.a(revocationBoundService, googleSignInOptions);
                    if (b2 != null) {
                        gcd gcdVar = a2.i;
                        Context context = a2.a;
                        if (a2.l() == 3) {
                            z = true;
                        } else {
                            z = false;
                        }
                        qed.a.a("Revoking access", new Object[0]);
                        String e3 = bab.a(context).e("refreshToken");
                        qed.b(context);
                        if (z) {
                            if (e3 == null) {
                                wh0 wh0Var = ced.c;
                                Status status = new Status(4, null, null, null);
                                w1f.a("Status code must not be SUCCESS", !status.b());
                                basePendingResult = new vcd(status);
                                basePendingResult.a(status);
                            } else {
                                ced cedVar = new ced(e3);
                                new Thread(cedVar).start();
                                basePendingResult = cedVar.b;
                            }
                        } else {
                            oed oedVar = new oed(gcdVar, (byte) 1);
                            gcdVar.b.d(1, oedVar);
                            basePendingResult = oedVar;
                        }
                        lmd.a(basePendingResult, new lof((byte) 29));
                    } else {
                        a2.k();
                    }
                }
                return true;
        }
    }

    public xdd(TaskCompletionSource taskCompletionSource) {
        super("com.google.android.gms.auth.api.identity.internal.IBeginSignInCallback", (byte) 2);
        this.c = taskCompletionSource;
    }
}
