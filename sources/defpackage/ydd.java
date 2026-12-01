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
public final class ydd extends n9d {
    public final byte b = 1;
    public final Object c;

    public ydd(RevocationBoundService revocationBoundService) {
        super("com.google.android.gms.auth.api.signin.internal.IRevocationService", (byte) 2);
        this.c = revocationBoundService;
    }

    public final void T() {
        if (v7f.a((RevocationBoundService) this.c, Binder.getCallingUid())) {
            return;
        }
        throw new SecurityException(nf4.o(Binder.getCallingUid(), "Calling UID ", " is not Google Play services."));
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
                ged.b(parcel);
                r5f.a((Status) ged.a(parcel, Status.CREATOR), (th0) ged.a(parcel, th0.CREATOR), (TaskCompletionSource) obj);
                return true;
            default:
                RevocationBoundService revocationBoundService = (RevocationBoundService) obj;
                if (i != 1) {
                    if (i != 2) {
                        return false;
                    }
                    T();
                    sed.c1(revocationBoundService).d1();
                } else {
                    T();
                    cab a = cab.a(revocationBoundService);
                    GoogleSignInAccount b2 = a.b();
                    GoogleSignInOptions googleSignInOptions = GoogleSignInOptions.w;
                    if (b2 != null) {
                        String e2 = a.e("defaultGoogleSignInAccount");
                        if (!TextUtils.isEmpty(e2) && (e = a.e(cab.f("googleSignInOptions", e2))) != null) {
                            try {
                                googleSignInOptions = GoogleSignInOptions.b(e);
                            } catch (JSONException unused) {
                            }
                        }
                        googleSignInOptions = null;
                    }
                    nc4 a2 = tte.a(revocationBoundService, googleSignInOptions);
                    if (b2 != null) {
                        hcd hcdVar = a2.i;
                        Context context = a2.a;
                        if (a2.l() == 3) {
                            z = true;
                        } else {
                            z = false;
                        }
                        red.a.a("Revoking access", new Object[0]);
                        String e3 = cab.a(context).e("refreshToken");
                        red.b(context);
                        if (z) {
                            if (e3 == null) {
                                wh0 wh0Var = ded.c;
                                Status status = new Status(4, null, null, null);
                                x1f.a("Status code must not be SUCCESS", !status.b());
                                basePendingResult = new wcd(status);
                                basePendingResult.a(status);
                            } else {
                                ded dedVar = new ded(e3);
                                new Thread(dedVar).start();
                                basePendingResult = dedVar.b;
                            }
                        } else {
                            ped pedVar = new ped(hcdVar, (byte) 1);
                            hcdVar.b.d(1, pedVar);
                            basePendingResult = pedVar;
                        }
                        mmd.a(basePendingResult, new mof((byte) 29));
                    } else {
                        a2.k();
                    }
                }
                return true;
        }
    }

    public ydd(TaskCompletionSource taskCompletionSource) {
        super("com.google.android.gms.auth.api.identity.internal.IBeginSignInCallback", (byte) 2);
        this.c = taskCompletionSource;
    }
}
