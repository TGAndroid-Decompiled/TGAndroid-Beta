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
public final class xed extends lad {
    public final byte b = 1;
    public final Object c;

    public xed(RevocationBoundService revocationBoundService) {
        super("com.google.android.gms.auth.api.signin.internal.IRevocationService", (byte) 2);
        this.c = revocationBoundService;
    }

    public final void T() {
        if (u8f.a((RevocationBoundService) this.c, Binder.getCallingUid())) {
            return;
        }
        throw new SecurityException(en4.n(Binder.getCallingUid(), "Calling UID ", " is not Google Play services."));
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
                ffd.b(parcel);
                p6f.a((Status) ffd.a(parcel, Status.CREATOR), (hi0) ffd.a(parcel, hi0.CREATOR), (TaskCompletionSource) obj);
                return true;
            default:
                RevocationBoundService revocationBoundService = (RevocationBoundService) obj;
                if (i != 1) {
                    if (i != 2) {
                        return false;
                    }
                    T();
                    rfd.c1(revocationBoundService).d1();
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
                    jd4 a2 = rue.a(revocationBoundService, googleSignInOptions);
                    if (b2 != null) {
                        fdd fddVar = a2.i;
                        Context context = a2.a;
                        if (a2.l() == 3) {
                            z = true;
                        } else {
                            z = false;
                        }
                        qfd.a.a("Revoking access", new Object[0]);
                        String e3 = vab.a(context).e("refreshToken");
                        qfd.b(context);
                        if (z) {
                            if (e3 == null) {
                                ki0 ki0Var = cfd.c;
                                Status status = new Status(4, null, null, null);
                                u2f.a("Status code must not be SUCCESS", !status.b());
                                basePendingResult = new udd(status);
                                basePendingResult.a(status);
                            } else {
                                cfd cfdVar = new cfd(e3);
                                new Thread(cfdVar).start();
                                basePendingResult = cfdVar.b;
                            }
                        } else {
                            ofd ofdVar = new ofd(fddVar, (byte) 1);
                            fddVar.b.d(1, ofdVar);
                            basePendingResult = ofdVar;
                        }
                        lnd.a(basePendingResult, new lpf((byte) 29));
                    } else {
                        a2.k();
                    }
                }
                return true;
        }
    }

    public xed(TaskCompletionSource taskCompletionSource) {
        super("com.google.android.gms.auth.api.identity.internal.IBeginSignInCallback", (byte) 2);
        this.c = taskCompletionSource;
    }
}
