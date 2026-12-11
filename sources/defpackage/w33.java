package defpackage;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.ResultReceiver;
import android.util.Log;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.Executor;
import org.json.JSONException;
public final class w33 extends ResultReceiver {
    public final byte a;
    public final Object b;

    public w33(fu6 fu6Var) {
        super(null);
        this.a = (byte) 5;
        this.b = new WeakReference(fu6Var);
    }

    @Override
    public final void onReceiveResult(int i, Bundle bundle) {
        j33 j33Var;
        String string;
        Bundle bundle2;
        b33 a;
        boolean z;
        byte[] bArr;
        b33 b33Var;
        zp5 zp5Var;
        boolean z2 = false;
        switch (this.a) {
            case 0:
                bundle.getClass();
                v33 v33Var = new v33(2, w43.a, r43.class, "createCredentialExceptionTypeToException", "createCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/CreateCredentialException;", 0, (byte) 0);
                x33 x33Var = (x33) this.b;
                Executor executor = x33Var.g;
                if (executor != null) {
                    n43 n43Var = x33Var.f;
                    if (n43Var != null) {
                        if (!w43.b(bundle, v33Var, executor, n43Var, x33Var.h)) {
                            int i2 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                            Intent intent = (Intent) w3e.a(bundle);
                            boolean z3 = w43.c;
                            if (i2 != z3) {
                                Log.w("CreatePublicKey", "Returned request code " + (z3 ? 1 : 0) + " does not match what was given " + i2);
                                return;
                            }
                            a2 a2Var = new a2(x33Var, (byte) 1);
                            CancellationSignal cancellationSignal = x33Var.h;
                            if (i != -1) {
                                ?? obj = new Object();
                                obj.a = new a33(uoe.a(i), (byte) 2);
                                if (i == 0) {
                                    obj.a = new z23("activity is cancelled by the user.");
                                }
                                v43 v43Var = new v43(a2Var, obj, (byte) 0);
                                CredentialProviderPlayServicesImpl.Companion.getClass();
                                if (!k53.a(cancellationSignal)) {
                                    v43Var.invoke();
                                }
                                z2 = true;
                            }
                            if (!z2) {
                                if (intent == null) {
                                    CancellationSignal cancellationSignal2 = x33Var.h;
                                    CredentialProviderPlayServicesImpl.Companion.getClass();
                                    if (!k53.a(cancellationSignal2)) {
                                        Executor executor2 = x33Var.g;
                                        if (executor2 != null) {
                                            executor2.execute(new r33(x33Var, (byte) 1));
                                            return;
                                        } else {
                                            fx5.e("executor");
                                            throw null;
                                        }
                                    }
                                    return;
                                }
                                int i3 = Build.VERSION.SDK_INT;
                                if (i3 >= 34) {
                                    j33Var = u4.b("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL", intent);
                                } else {
                                    Bundle bundleExtra = intent.getBundleExtra("android.service.credentials.extra.CREATE_CREDENTIAL_RESPONSE");
                                    if (bundleExtra == null || (string = bundleExtra.getString("androidx.credentials.provider.extra.CREATE_CREDENTIAL_RESPONSE_TYPE")) == null || (bundle2 = bundleExtra.getBundle("androidx.credentials.provider.extra.CREATE_CREDENTIAL_REQUEST_DATA")) == null) {
                                        j33Var = null;
                                    } else {
                                        j33Var = yne.a(string, bundle2);
                                    }
                                }
                                if (j33Var != null) {
                                    CancellationSignal cancellationSignal3 = x33Var.h;
                                    CredentialProviderPlayServicesImpl.Companion.getClass();
                                    if (!k53.a(cancellationSignal3)) {
                                        Executor executor3 = x33Var.g;
                                        if (executor3 != null) {
                                            executor3.execute(new gx2(x33Var, j33Var, (byte) 12));
                                            return;
                                        } else {
                                            fx5.e("executor");
                                            throw null;
                                        }
                                    }
                                    return;
                                }
                                if (i3 >= 34) {
                                    a = u4.a(intent);
                                } else {
                                    int i4 = b33.a;
                                    Bundle bundleExtra2 = intent.getBundleExtra("android.service.credentials.extra.CREATE_CREDENTIAL_EXCEPTION");
                                    if (bundleExtra2 == null) {
                                        a = null;
                                    } else {
                                        String string2 = bundleExtra2.getString("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_TYPE");
                                        if (string2 != null) {
                                            a = jme.a(bundleExtra2.getCharSequence("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_MESSAGE"), string2);
                                        } else {
                                            ih6.i("Bundle was missing exception type.");
                                            return;
                                        }
                                    }
                                }
                                CancellationSignal cancellationSignal4 = x33Var.h;
                                CredentialProviderPlayServicesImpl.Companion.getClass();
                                if (!k53.a(cancellationSignal4)) {
                                    Executor executor4 = x33Var.g;
                                    if (executor4 != null) {
                                        executor4.execute(new t33(x33Var, a, (byte) 1));
                                        return;
                                    } else {
                                        fx5.e("executor");
                                        throw null;
                                    }
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    fx5.e("callback");
                    throw null;
                }
                fx5.e("executor");
                throw null;
            case 1:
                bundle.getClass();
                v33 v33Var2 = new v33(2, w43.a, r43.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0, (byte) 1);
                u43 u43Var = (u43) this.b;
                if (!w43.b(bundle, v33Var2, u43Var.f(), u43Var.e(), u43Var.h)) {
                    int i5 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                    Intent intent2 = (Intent) bundle.getParcelable("RESULT_DATA");
                    boolean z4 = w43.c;
                    if (i5 != z4) {
                        Log.w("BeginSignIn", "Returned request code " + (z4 ? 1 : 0) + " which  does not match what was given " + i5);
                        return;
                    }
                    a2 a2Var2 = new a2(u43Var, (byte) 2);
                    CancellationSignal cancellationSignal5 = u43Var.h;
                    if (i != -1) {
                        ?? obj2 = new Object();
                        obj2.a = new xy4(uoe.a(i), (byte) 2);
                        if (i == 0) {
                            obj2.a = new vy4("activity is cancelled by the user.");
                        }
                        v43 v43Var2 = new v43(a2Var2, obj2, (byte) 1);
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!k53.a(cancellationSignal5)) {
                            v43Var2.invoke();
                            return;
                        }
                        return;
                    }
                    try {
                        qye.a(u43Var.e);
                        bz4 d = u43Var.d(fhd.f(intent2));
                        CancellationSignal cancellationSignal6 = u43Var.h;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!k53.a(cancellationSignal6)) {
                            u43Var.f().execute(new gx2(u43Var, d, (byte) 16));
                            return;
                        }
                        return;
                    } catch (ap e) {
                        ?? obj3 = new Object();
                        obj3.a = new xy4(e.getMessage(), (byte) 2);
                        if (e.getStatusCode() == 16) {
                            obj3.a = new vy4(e.getMessage());
                        } else if (w43.b.contains(Integer.valueOf(e.getStatusCode()))) {
                            obj3.a = new zy4(e.getMessage());
                        }
                        CancellationSignal cancellationSignal7 = u43Var.h;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!k53.a(cancellationSignal7)) {
                            u43Var.f().execute(new gx2(u43Var, (Object) obj3, (byte) 17));
                            return;
                        }
                        return;
                    } catch (yy4 e2) {
                        CancellationSignal cancellationSignal8 = u43Var.h;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!k53.a(cancellationSignal8)) {
                            u43Var.f().execute(new t43(u43Var, e2, (byte) 1));
                            return;
                        }
                        return;
                    } catch (Throwable th) {
                        xy4 xy4Var = new xy4(th.getMessage(), (byte) 2);
                        CancellationSignal cancellationSignal9 = u43Var.h;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!k53.a(cancellationSignal9)) {
                            u43Var.f().execute(new gx2(u43Var, xy4Var, (byte) 15));
                            return;
                        }
                        return;
                    }
                }
                return;
            case 2:
                bundle.getClass();
                v33 v33Var3 = new v33(2, w43.a, r43.class, "createCredentialExceptionTypeToException", "createCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/CreateCredentialException;", 0, (byte) 2);
                b53 b53Var = (b53) this.b;
                Executor executor5 = b53Var.g;
                if (executor5 != null) {
                    n43 n43Var2 = b53Var.f;
                    if (n43Var2 != null) {
                        if (!w43.b(bundle, v33Var3, executor5, n43Var2, b53Var.h)) {
                            int i6 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                            Intent intent3 = (Intent) bundle.getParcelable("RESULT_DATA");
                            boolean z5 = w43.c;
                            if (i6 != z5) {
                                Log.w("CreatePublicKey", "Returned request code " + (z5 ? 1 : 0) + " does not match what was given " + i6);
                                return;
                            }
                            a2 a2Var3 = new a2(b53Var, (byte) 3);
                            CancellationSignal cancellationSignal10 = b53Var.h;
                            if (i != -1) {
                                ?? obj4 = new Object();
                                obj4.a = new a33(uoe.a(i), (byte) 2);
                                if (i == 0) {
                                    obj4.a = new z23("activity is cancelled by the user.");
                                }
                                v43 v43Var3 = new v43(a2Var3, obj4, (byte) 0);
                                CredentialProviderPlayServicesImpl.Companion.getClass();
                                if (!k53.a(cancellationSignal10)) {
                                    v43Var3.invoke();
                                }
                                z = true;
                            } else {
                                z = false;
                            }
                            if (!z) {
                                if (intent3 != null) {
                                    bArr = intent3.getByteArrayExtra("FIDO2_CREDENTIAL_EXTRA");
                                } else {
                                    bArr = null;
                                }
                                if (bArr == null) {
                                    k53 k53Var = CredentialProviderPlayServicesImpl.Companion;
                                    CancellationSignal cancellationSignal11 = b53Var.h;
                                    k53Var.getClass();
                                    if (!k53.a(cancellationSignal11)) {
                                        Executor executor6 = b53Var.g;
                                        if (executor6 != null) {
                                            executor6.execute(new z43(b53Var, (byte) 1));
                                            return;
                                        } else {
                                            fx5.e("executor");
                                            throw null;
                                        }
                                    }
                                    return;
                                }
                                u59 u59Var = (u59) j7f.a(bArr, u59.CREATOR);
                                u59Var.getClass();
                                LinkedHashMap linkedHashMap = v59.a;
                                c4 c4Var = u59Var.d;
                                c4 c4Var2 = c4Var;
                                if (c4Var == null) {
                                    c4 c4Var3 = u59Var.e;
                                    c4Var2 = c4Var3;
                                    if (c4Var3 == null) {
                                        c4 c4Var4 = u59Var.f;
                                        c4Var2 = c4Var4;
                                        if (c4Var4 == null) {
                                            xpb.d("No response set.");
                                            return;
                                        }
                                    }
                                }
                                if (c4Var2 instanceof k60) {
                                    k60 k60Var = (k60) c4Var2;
                                    z64 z64Var = k60Var.a;
                                    z64Var.getClass();
                                    i1 i1Var = (i1) v59.a.get(z64Var);
                                    String str = k60Var.b;
                                    if (i1Var == null) {
                                        b33Var = new y33(new i1((byte) 26), j10.i("unknown fido gms exception - ", str));
                                    } else if (z64Var == z64.NOT_ALLOWED_ERR && str != null && mlb.f(0, 2, str, "Unable to get sync account") >= 0) {
                                        b33Var = new z23("Passkey registration was cancelled by the user.");
                                    } else {
                                        b33Var = new y33(i1Var, str);
                                    }
                                } else {
                                    b33Var = null;
                                }
                                if (b33Var != null) {
                                    CancellationSignal cancellationSignal12 = b53Var.h;
                                    CredentialProviderPlayServicesImpl.Companion.getClass();
                                    if (!k53.a(cancellationSignal12)) {
                                        Executor executor7 = b53Var.g;
                                        if (executor7 != null) {
                                            executor7.execute(new a53(b53Var, b33Var, (byte) 1));
                                            return;
                                        } else {
                                            fx5.e("executor");
                                            throw null;
                                        }
                                    }
                                    return;
                                }
                                try {
                                    a43 e3 = b53.e(u59Var);
                                    CancellationSignal cancellationSignal13 = b53Var.h;
                                    CredentialProviderPlayServicesImpl.Companion.getClass();
                                    if (!k53.a(cancellationSignal13)) {
                                        Executor executor8 = b53Var.g;
                                        if (executor8 != null) {
                                            executor8.execute(new gx2(b53Var, e3, (byte) 19));
                                            return;
                                        } else {
                                            fx5.e("executor");
                                            throw null;
                                        }
                                    }
                                    return;
                                } catch (JSONException e4) {
                                    CancellationSignal cancellationSignal14 = b53Var.h;
                                    CredentialProviderPlayServicesImpl.Companion.getClass();
                                    if (!k53.a(cancellationSignal14)) {
                                        Executor executor9 = b53Var.g;
                                        if (executor9 != null) {
                                            executor9.execute(new x43(b53Var, e4, (byte) 0));
                                            return;
                                        } else {
                                            fx5.e("executor");
                                            throw null;
                                        }
                                    }
                                    return;
                                } catch (Throwable th2) {
                                    CancellationSignal cancellationSignal15 = b53Var.h;
                                    CredentialProviderPlayServicesImpl.Companion.getClass();
                                    if (!k53.a(cancellationSignal15)) {
                                        Executor executor10 = b53Var.g;
                                        if (executor10 != null) {
                                            executor10.execute(new y43(b53Var, th2, (byte) 0));
                                            return;
                                        } else {
                                            fx5.e("executor");
                                            throw null;
                                        }
                                    }
                                    return;
                                }
                            }
                            return;
                        }
                        return;
                    }
                    fx5.e("callback");
                    throw null;
                }
                fx5.e("executor");
                throw null;
            case 3:
                bundle.getClass();
                v33 v33Var4 = new v33(2, w43.a, r43.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0, (byte) 3);
                h53 h53Var = (h53) this.b;
                Executor executor11 = h53Var.g;
                if (executor11 != null) {
                    n43 n43Var3 = h53Var.f;
                    if (n43Var3 != null) {
                        if (!w43.b(bundle, v33Var4, executor11, n43Var3, h53Var.h)) {
                            int i7 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                            Intent intent4 = (Intent) w3e.a(bundle);
                            Executor executor12 = h53Var.g;
                            if (executor12 != null) {
                                n43 n43Var4 = h53Var.f;
                                if (n43Var4 != null) {
                                    t6f.a(i7, i, intent4, executor12, n43Var4, h53Var.h);
                                    return;
                                } else {
                                    fx5.e("callback");
                                    throw null;
                                }
                            }
                            fx5.e("executor");
                            throw null;
                        }
                        return;
                    }
                    fx5.e("callback");
                    throw null;
                }
                fx5.e("executor");
                throw null;
            case 4:
                bundle.getClass();
                v33 v33Var5 = new v33(2, w43.a, r43.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0, (byte) 4);
                wy4 wy4Var = (wy4) this.b;
                Executor executor13 = wy4Var.g;
                if (executor13 != null) {
                    n43 n43Var5 = wy4Var.f;
                    if (n43Var5 != null) {
                        if (!w43.b(bundle, v33Var5, executor13, n43Var5, wy4Var.h)) {
                            int i8 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                            Intent intent5 = (Intent) w3e.a(bundle);
                            Executor executor14 = wy4Var.g;
                            if (executor14 != null) {
                                n43 n43Var6 = wy4Var.f;
                                if (n43Var6 != null) {
                                    t6f.a(i8, i, intent5, executor14, n43Var6, wy4Var.h);
                                    return;
                                } else {
                                    fx5.e("callback");
                                    throw null;
                                }
                            }
                            fx5.e("executor");
                            throw null;
                        }
                        return;
                    }
                    fx5.e("callback");
                    throw null;
                }
                fx5.e("executor");
                throw null;
            default:
                fu6 fu6Var = (fu6) ((WeakReference) this.b).get();
                if (fu6Var != null && bundle != null) {
                    synchronized (fu6Var.b) {
                        v27 v27Var = fu6Var.e;
                        IBinder binder = bundle.getBinder("android.support.v4.media.session.EXTRA_BINDER");
                        int i9 = l27.b;
                        if (binder == null) {
                            zp5Var = null;
                        } else {
                            IInterface queryLocalInterface = binder.queryLocalInterface("android.support.v4.media.session.IMediaSession");
                            if (queryLocalInterface != null && (queryLocalInterface instanceof zp5)) {
                                zp5Var = (zp5) queryLocalInterface;
                            } else {
                                ?? obj5 = new Object();
                                obj5.a = binder;
                                zp5Var = obj5;
                            }
                        }
                        v27Var.b(zp5Var);
                        fu6Var.e.c(m58.b(bundle));
                        ArrayList arrayList = fu6Var.c;
                        if (fu6Var.e.a() != null) {
                            Iterator it = arrayList.iterator();
                            if (!it.hasNext()) {
                                arrayList.clear();
                            } else if (it.next() != null) {
                                odc.d();
                            } else {
                                fu6Var.d.put(null, new cu6());
                                throw null;
                            }
                        }
                    }
                    return;
                }
                return;
        }
    }

    public w33(w43 w43Var, Handler handler, byte b) {
        super(handler);
        this.a = b;
        this.b = w43Var;
    }
}
