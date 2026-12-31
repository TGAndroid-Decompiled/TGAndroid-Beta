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
public final class y13 extends ResultReceiver {
    public final byte a;
    public final Object b;

    public y13(os6 os6Var) {
        super(null);
        this.a = (byte) 5;
        this.b = new WeakReference(os6Var);
    }

    @Override
    public final void onReceiveResult(int i, Bundle bundle) {
        m13 m13Var;
        String string;
        Bundle bundle2;
        e13 a;
        boolean z;
        byte[] bArr;
        e13 e13Var;
        wn5 wn5Var;
        boolean z2 = false;
        switch (this.a) {
            case 0:
                bundle.getClass();
                x13 x13Var = new x13(2, y23.a, t23.class, "createCredentialExceptionTypeToException", "createCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/CreateCredentialException;", 0, (byte) 0);
                z13 z13Var = (z13) this.b;
                Executor executor = z13Var.g;
                if (executor != null) {
                    p23 p23Var = z13Var.f;
                    if (p23Var != null) {
                        if (!y23.b(bundle, x13Var, executor, p23Var, z13Var.h)) {
                            int i2 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                            Intent intent = (Intent) d5h.a(bundle);
                            boolean z3 = y23.c;
                            if (i2 != z3) {
                                Log.w("CreatePublicKey", "Returned request code " + (z3 ? 1 : 0) + " does not match what was given " + i2);
                                return;
                            }
                            z1 z1Var = new z1(z13Var, (byte) 1);
                            CancellationSignal cancellationSignal = z13Var.h;
                            if (i != -1) {
                                ?? obj = new Object();
                                obj.a = new d13(orh.a(i), (byte) 2);
                                if (i == 0) {
                                    obj.a = new c13("activity is cancelled by the user.");
                                }
                                x23 x23Var = new x23(z1Var, obj, (byte) 0);
                                CredentialProviderPlayServicesImpl.Companion.getClass();
                                if (!m33.a(cancellationSignal)) {
                                    x23Var.invoke();
                                }
                                z2 = true;
                            }
                            if (!z2) {
                                if (intent == null) {
                                    CancellationSignal cancellationSignal2 = z13Var.h;
                                    CredentialProviderPlayServicesImpl.Companion.getClass();
                                    if (!m33.a(cancellationSignal2)) {
                                        Executor executor2 = z13Var.g;
                                        if (executor2 != null) {
                                            executor2.execute(new t13(z13Var, (byte) 1));
                                            return;
                                        } else {
                                            lv5.f("executor");
                                            throw null;
                                        }
                                    }
                                    return;
                                }
                                int i3 = Build.VERSION.SDK_INT;
                                if (i3 >= 34) {
                                    m13Var = w4.e("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL", intent);
                                } else {
                                    Bundle bundleExtra = intent.getBundleExtra("android.service.credentials.extra.CREATE_CREDENTIAL_RESPONSE");
                                    if (bundleExtra == null || (string = bundleExtra.getString("androidx.credentials.provider.extra.CREATE_CREDENTIAL_RESPONSE_TYPE")) == null || (bundle2 = bundleExtra.getBundle("androidx.credentials.provider.extra.CREATE_CREDENTIAL_REQUEST_DATA")) == null) {
                                        m13Var = null;
                                    } else {
                                        m13Var = hrh.a(string, bundle2);
                                    }
                                }
                                if (m13Var != null) {
                                    CancellationSignal cancellationSignal3 = z13Var.h;
                                    CredentialProviderPlayServicesImpl.Companion.getClass();
                                    if (!m33.a(cancellationSignal3)) {
                                        Executor executor3 = z13Var.g;
                                        if (executor3 != null) {
                                            executor3.execute(new kv2(z13Var, m13Var, (byte) 12));
                                            return;
                                        } else {
                                            lv5.f("executor");
                                            throw null;
                                        }
                                    }
                                    return;
                                }
                                if (i3 >= 34) {
                                    a = w4.d(intent);
                                } else {
                                    int i4 = e13.a;
                                    Bundle bundleExtra2 = intent.getBundleExtra("android.service.credentials.extra.CREATE_CREDENTIAL_EXCEPTION");
                                    if (bundleExtra2 == null) {
                                        a = null;
                                    } else {
                                        String string2 = bundleExtra2.getString("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_TYPE");
                                        if (string2 != null) {
                                            a = jqh.a(bundleExtra2.getCharSequence("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_MESSAGE"), string2);
                                        } else {
                                            qf6.j("Bundle was missing exception type.");
                                            return;
                                        }
                                    }
                                }
                                CancellationSignal cancellationSignal4 = z13Var.h;
                                CredentialProviderPlayServicesImpl.Companion.getClass();
                                if (!m33.a(cancellationSignal4)) {
                                    Executor executor4 = z13Var.g;
                                    if (executor4 != null) {
                                        executor4.execute(new v13(z13Var, a, (byte) 1));
                                        return;
                                    } else {
                                        lv5.f("executor");
                                        throw null;
                                    }
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    lv5.f("callback");
                    throw null;
                }
                lv5.f("executor");
                throw null;
            case 1:
                bundle.getClass();
                x13 x13Var2 = new x13(2, y23.a, t23.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0, (byte) 1);
                w23 w23Var = (w23) this.b;
                if (!y23.b(bundle, x13Var2, w23Var.f(), w23Var.e(), w23Var.h)) {
                    int i5 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                    Intent intent2 = (Intent) bundle.getParcelable("RESULT_DATA");
                    boolean z4 = y23.c;
                    if (i5 != z4) {
                        Log.w("BeginSignIn", "Returned request code " + (z4 ? 1 : 0) + " which  does not match what was given " + i5);
                        return;
                    }
                    z1 z1Var2 = new z1(w23Var, (byte) 2);
                    CancellationSignal cancellationSignal5 = w23Var.h;
                    if (i != -1) {
                        ?? obj2 = new Object();
                        obj2.a = new ay4(orh.a(i), (byte) 2);
                        if (i == 0) {
                            obj2.a = new yx4("activity is cancelled by the user.");
                        }
                        x23 x23Var2 = new x23(z1Var2, obj2, (byte) 1);
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!m33.a(cancellationSignal5)) {
                            x23Var2.invoke();
                            return;
                        }
                        return;
                    }
                    try {
                        t0i.a(w23Var.e);
                        ey4 d = w23Var.d(lhg.f(intent2));
                        CancellationSignal cancellationSignal6 = w23Var.h;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!m33.a(cancellationSignal6)) {
                            w23Var.f().execute(new kv2(w23Var, d, (byte) 16));
                            return;
                        }
                        return;
                    } catch (by4 e) {
                        CancellationSignal cancellationSignal7 = w23Var.h;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!m33.a(cancellationSignal7)) {
                            w23Var.f().execute(new v23(w23Var, e, (byte) 1));
                            return;
                        }
                        return;
                    } catch (pp e2) {
                        ?? obj3 = new Object();
                        obj3.a = new ay4(e2.getMessage(), (byte) 2);
                        if (e2.getStatusCode() == 16) {
                            obj3.a = new yx4(e2.getMessage());
                        } else if (y23.b.contains(Integer.valueOf(e2.getStatusCode()))) {
                            obj3.a = new cy4(e2.getMessage());
                        }
                        CancellationSignal cancellationSignal8 = w23Var.h;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!m33.a(cancellationSignal8)) {
                            w23Var.f().execute(new kv2(w23Var, (Object) obj3, (byte) 17));
                            return;
                        }
                        return;
                    } catch (Throwable th) {
                        ay4 ay4Var = new ay4(th.getMessage(), (byte) 2);
                        CancellationSignal cancellationSignal9 = w23Var.h;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!m33.a(cancellationSignal9)) {
                            w23Var.f().execute(new kv2(w23Var, ay4Var, (byte) 15));
                            return;
                        }
                        return;
                    }
                }
                return;
            case 2:
                bundle.getClass();
                x13 x13Var3 = new x13(2, y23.a, t23.class, "createCredentialExceptionTypeToException", "createCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/CreateCredentialException;", 0, (byte) 2);
                d33 d33Var = (d33) this.b;
                Executor executor5 = d33Var.g;
                if (executor5 != null) {
                    p23 p23Var2 = d33Var.f;
                    if (p23Var2 != null) {
                        if (!y23.b(bundle, x13Var3, executor5, p23Var2, d33Var.h)) {
                            int i6 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                            Intent intent3 = (Intent) bundle.getParcelable("RESULT_DATA");
                            boolean z5 = y23.c;
                            if (i6 != z5) {
                                Log.w("CreatePublicKey", "Returned request code " + (z5 ? 1 : 0) + " does not match what was given " + i6);
                                return;
                            }
                            z1 z1Var3 = new z1(d33Var, (byte) 3);
                            CancellationSignal cancellationSignal10 = d33Var.h;
                            if (i != -1) {
                                ?? obj4 = new Object();
                                obj4.a = new d13(orh.a(i), (byte) 2);
                                if (i == 0) {
                                    obj4.a = new c13("activity is cancelled by the user.");
                                }
                                x23 x23Var3 = new x23(z1Var3, obj4, (byte) 0);
                                CredentialProviderPlayServicesImpl.Companion.getClass();
                                if (!m33.a(cancellationSignal10)) {
                                    x23Var3.invoke();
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
                                    m33 m33Var = CredentialProviderPlayServicesImpl.Companion;
                                    CancellationSignal cancellationSignal11 = d33Var.h;
                                    m33Var.getClass();
                                    if (!m33.a(cancellationSignal11)) {
                                        Executor executor6 = d33Var.g;
                                        if (executor6 != null) {
                                            executor6.execute(new b33(d33Var, (byte) 1));
                                            return;
                                        } else {
                                            lv5.f("executor");
                                            throw null;
                                        }
                                    }
                                    return;
                                }
                                s29 s29Var = (s29) q8i.a(bArr, s29.CREATOR);
                                s29Var.getClass();
                                LinkedHashMap linkedHashMap = t29.a;
                                ow9 ow9Var = s29Var.d;
                                ow9 ow9Var2 = ow9Var;
                                if (ow9Var == null) {
                                    ow9 ow9Var3 = s29Var.e;
                                    ow9Var2 = ow9Var3;
                                    if (ow9Var3 == null) {
                                        ow9 ow9Var4 = s29Var.f;
                                        ow9Var2 = ow9Var4;
                                        if (ow9Var4 == null) {
                                            une.b("No response set.");
                                            return;
                                        }
                                    }
                                }
                                if (ow9Var2 instanceof z60) {
                                    z60 z60Var = (z60) ow9Var2;
                                    w54 w54Var = z60Var.a;
                                    w54Var.getClass();
                                    h1 h1Var = (h1) t29.a.get(w54Var);
                                    String str = z60Var.b;
                                    if (h1Var == null) {
                                        e13Var = new a23(new h1((byte) 26), c50.i("unknown fido gms exception - ", str));
                                    } else if (w54Var == w54.NOT_ALLOWED_ERR && str != null && zfb.f(0, 2, str, "Unable to get sync account") >= 0) {
                                        e13Var = new c13("Passkey registration was cancelled by the user.");
                                    } else {
                                        e13Var = new a23(h1Var, str);
                                    }
                                } else {
                                    e13Var = null;
                                }
                                if (e13Var != null) {
                                    CancellationSignal cancellationSignal12 = d33Var.h;
                                    CredentialProviderPlayServicesImpl.Companion.getClass();
                                    if (!m33.a(cancellationSignal12)) {
                                        Executor executor7 = d33Var.g;
                                        if (executor7 != null) {
                                            executor7.execute(new c33(d33Var, e13Var, (byte) 1));
                                            return;
                                        } else {
                                            lv5.f("executor");
                                            throw null;
                                        }
                                    }
                                    return;
                                }
                                try {
                                    c23 e3 = d33.e(s29Var);
                                    CancellationSignal cancellationSignal13 = d33Var.h;
                                    CredentialProviderPlayServicesImpl.Companion.getClass();
                                    if (!m33.a(cancellationSignal13)) {
                                        Executor executor8 = d33Var.g;
                                        if (executor8 != null) {
                                            executor8.execute(new kv2(d33Var, e3, (byte) 19));
                                            return;
                                        } else {
                                            lv5.f("executor");
                                            throw null;
                                        }
                                    }
                                    return;
                                } catch (JSONException e4) {
                                    CancellationSignal cancellationSignal14 = d33Var.h;
                                    CredentialProviderPlayServicesImpl.Companion.getClass();
                                    if (!m33.a(cancellationSignal14)) {
                                        Executor executor9 = d33Var.g;
                                        if (executor9 != null) {
                                            executor9.execute(new z23(d33Var, e4, (byte) 0));
                                            return;
                                        } else {
                                            lv5.f("executor");
                                            throw null;
                                        }
                                    }
                                    return;
                                } catch (Throwable th2) {
                                    CancellationSignal cancellationSignal15 = d33Var.h;
                                    CredentialProviderPlayServicesImpl.Companion.getClass();
                                    if (!m33.a(cancellationSignal15)) {
                                        Executor executor10 = d33Var.g;
                                        if (executor10 != null) {
                                            executor10.execute(new a33(d33Var, th2, (byte) 0));
                                            return;
                                        } else {
                                            lv5.f("executor");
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
                    lv5.f("callback");
                    throw null;
                }
                lv5.f("executor");
                throw null;
            case 3:
                bundle.getClass();
                x13 x13Var4 = new x13(2, y23.a, t23.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0, (byte) 3);
                j33 j33Var = (j33) this.b;
                Executor executor11 = j33Var.g;
                if (executor11 != null) {
                    p23 p23Var3 = j33Var.f;
                    if (p23Var3 != null) {
                        if (!y23.b(bundle, x13Var4, executor11, p23Var3, j33Var.h)) {
                            int i7 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                            Intent intent4 = (Intent) d5h.a(bundle);
                            Executor executor12 = j33Var.g;
                            if (executor12 != null) {
                                p23 p23Var4 = j33Var.f;
                                if (p23Var4 != null) {
                                    w7i.a(i7, i, intent4, executor12, p23Var4, j33Var.h);
                                    return;
                                } else {
                                    lv5.f("callback");
                                    throw null;
                                }
                            }
                            lv5.f("executor");
                            throw null;
                        }
                        return;
                    }
                    lv5.f("callback");
                    throw null;
                }
                lv5.f("executor");
                throw null;
            case 4:
                bundle.getClass();
                x13 x13Var5 = new x13(2, y23.a, t23.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0, (byte) 4);
                zx4 zx4Var = (zx4) this.b;
                Executor executor13 = zx4Var.g;
                if (executor13 != null) {
                    p23 p23Var5 = zx4Var.f;
                    if (p23Var5 != null) {
                        if (!y23.b(bundle, x13Var5, executor13, p23Var5, zx4Var.h)) {
                            int i8 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                            Intent intent5 = (Intent) d5h.a(bundle);
                            Executor executor14 = zx4Var.g;
                            if (executor14 != null) {
                                p23 p23Var6 = zx4Var.f;
                                if (p23Var6 != null) {
                                    w7i.a(i8, i, intent5, executor14, p23Var6, zx4Var.h);
                                    return;
                                } else {
                                    lv5.f("callback");
                                    throw null;
                                }
                            }
                            lv5.f("executor");
                            throw null;
                        }
                        return;
                    }
                    lv5.f("callback");
                    throw null;
                }
                lv5.f("executor");
                throw null;
            default:
                os6 os6Var = (os6) ((WeakReference) this.b).get();
                if (os6Var != null && bundle != null) {
                    synchronized (os6Var.b) {
                        d17 d17Var = os6Var.e;
                        IBinder binder = bundle.getBinder("android.support.v4.media.session.EXTRA_BINDER");
                        int i9 = t07.b;
                        if (binder == null) {
                            wn5Var = null;
                        } else {
                            IInterface queryLocalInterface = binder.queryLocalInterface("android.support.v4.media.session.IMediaSession");
                            if (queryLocalInterface != null && (queryLocalInterface instanceof wn5)) {
                                wn5Var = (wn5) queryLocalInterface;
                            } else {
                                ?? obj5 = new Object();
                                obj5.a = binder;
                                wn5Var = obj5;
                            }
                        }
                        d17Var.b(wn5Var);
                        os6Var.e.c(f48.b(bundle));
                        ArrayList arrayList = os6Var.c;
                        if (os6Var.e.a() != null) {
                            Iterator it = arrayList.iterator();
                            if (!it.hasNext()) {
                                arrayList.clear();
                            } else if (it.next() != null) {
                                v8f.e();
                            } else {
                                os6Var.d.put(null, new ls6());
                                throw null;
                            }
                        }
                    }
                    return;
                }
                return;
        }
    }

    public y13(y23 y23Var, Handler handler, byte b) {
        super(handler);
        this.a = b;
        this.b = y23Var;
    }
}
