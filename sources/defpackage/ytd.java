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
public final class ytd extends jpd {
    public final byte b = 1;
    public final Object c;

    public ytd(RevocationBoundService revocationBoundService) {
        super("com.google.android.gms.auth.api.signin.internal.IRevocationService", (byte) 2);
        this.c = revocationBoundService;
    }

    public final void T() {
        if (hof.a((RevocationBoundService) this.c, Binder.getCallingUid())) {
            return;
        }
        throw new SecurityException(nk4.p(Binder.getCallingUid(), "Calling UID ", " is not Google Play services."));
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
                gud.b(parcel);
                amf.a((Status) gud.a(parcel, Status.CREATOR), (ej0) gud.a(parcel, ej0.CREATOR), (TaskCompletionSource) obj);
                return true;
            default:
                RevocationBoundService revocationBoundService = (RevocationBoundService) obj;
                if (i != 1) {
                    if (i != 2) {
                        return false;
                    }
                    T();
                    sud.o1(revocationBoundService).w1();
                } else {
                    T();
                    tmb a = tmb.a(revocationBoundService);
                    GoogleSignInAccount b2 = a.b();
                    GoogleSignInOptions googleSignInOptions = GoogleSignInOptions.w;
                    if (b2 != null) {
                        String e2 = a.e("defaultGoogleSignInAccount");
                        if (!TextUtils.isEmpty(e2) && (e = a.e(tmb.f("googleSignInOptions", e2))) != null) {
                            try {
                                googleSignInOptions = GoogleSignInOptions.b(e);
                            } catch (JSONException unused) {
                            }
                        }
                        googleSignInOptions = null;
                    }
                    di4 a2 = baf.a(revocationBoundService, googleSignInOptions);
                    if (b2 != null) {
                        esd esdVar = a2.i;
                        Context context = a2.a;
                        if (a2.l() == 3) {
                            z = true;
                        } else {
                            z = false;
                        }
                        rud.a.a("Revoking access", new Object[0]);
                        String e3 = tmb.a(context).e("refreshToken");
                        rud.b(context);
                        if (z) {
                            if (e3 == null) {
                                hj0 hj0Var = dud.c;
                                Status status = new Status(4, null, null, null);
                                mif.a("Status code must not be SUCCESS", !status.b());
                                basePendingResult = new tsd(status);
                                basePendingResult.a(status);
                            } else {
                                dud dudVar = new dud(e3);
                                new Thread(dudVar).start();
                                basePendingResult = dudVar.b;
                            }
                        } else {
                            pud pudVar = new pud(esdVar, (byte) 1);
                            esdVar.b.d(1, pudVar);
                            basePendingResult = pudVar;
                        }
                        g2e.a(basePendingResult, new Object());
                    } else {
                        a2.k();
                    }
                }
                return true;
        }
    }

    public ytd(TaskCompletionSource taskCompletionSource) {
        super("com.google.android.gms.auth.api.identity.internal.IBeginSignInCallback", (byte) 2);
        this.c = taskCompletionSource;
    }
}
