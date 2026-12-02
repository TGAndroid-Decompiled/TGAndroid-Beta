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
public final class yed extends mad {
    public final byte b = 1;
    public final Object c;

    public yed(RevocationBoundService revocationBoundService) {
        super("com.google.android.gms.auth.api.signin.internal.IRevocationService", (byte) 2);
        this.c = revocationBoundService;
    }

    public final void T() {
        if (v8f.a((RevocationBoundService) this.c, Binder.getCallingUid())) {
            return;
        }
        throw new SecurityException(jg4.n(Binder.getCallingUid(), "Calling UID ", " is not Google Play services."));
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
                gfd.b(parcel);
                q6f.a((Status) gfd.a(parcel, Status.CREATOR), (gi0) gfd.a(parcel, gi0.CREATOR), (TaskCompletionSource) obj);
                return true;
            default:
                RevocationBoundService revocationBoundService = (RevocationBoundService) obj;
                if (i != 1) {
                    if (i != 2) {
                        return false;
                    }
                    T();
                    sfd.c1(revocationBoundService).d1();
                } else {
                    T();
                    vab a = vab.a(revocationBoundService);
                    GoogleSignInAccount b2 = a.b();
                    GoogleSignInOptions googleSignInOptions = GoogleSignInOptions.w;
                    if (b2 != null) {
                        String e2 = a.e("defaultGoogleSignInAccount");
                        if (!TextUtils.isEmpty(e2) && (e = a.e(vab.f("googleSignInOptions", e2))) != null) {
                            try {
                                googleSignInOptions = GoogleSignInOptions.b(e);
                            } catch (JSONException unused) {
                            }
                        }
                        googleSignInOptions = null;
                    }
                    jd4 a2 = sue.a(revocationBoundService, googleSignInOptions);
                    if (b2 != null) {
                        gdd gddVar = a2.i;
                        Context context = a2.a;
                        if (a2.l() == 3) {
                            z = true;
                        } else {
                            z = false;
                        }
                        rfd.a.a("Revoking access", new Object[0]);
                        String e3 = vab.a(context).e("refreshToken");
                        rfd.b(context);
                        if (z) {
                            if (e3 == null) {
                                ji0 ji0Var = dfd.c;
                                Status status = new Status(4, null, null, null);
                                v2f.a("Status code must not be SUCCESS", !status.b());
                                basePendingResult = new vdd(status);
                                basePendingResult.a(status);
                            } else {
                                dfd dfdVar = new dfd(e3);
                                new Thread(dfdVar).start();
                                basePendingResult = dfdVar.b;
                            }
                        } else {
                            pfd pfdVar = new pfd(gddVar, (byte) 1);
                            gddVar.b.d(1, pfdVar);
                            basePendingResult = pfdVar;
                        }
                        mnd.a(basePendingResult, new mpf((byte) 29));
                    } else {
                        a2.k();
                    }
                }
                return true;
        }
    }

    public yed(TaskCompletionSource taskCompletionSource) {
        super("com.google.android.gms.auth.api.identity.internal.IBeginSignInCallback", (byte) 2);
        this.c = taskCompletionSource;
    }
}
