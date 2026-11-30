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
public final class z13 extends ResultReceiver {
    public final byte a;
    public final Object b;

    public z13(bq6 bq6Var) {
        super(null);
        this.a = (byte) 5;
        this.b = new WeakReference(bq6Var);
    }

    @Override
    public final void onReceiveResult(int i, Bundle bundle) {
        m13 m13Var;
        String string;
        Bundle bundle2;
        f13 a;
        boolean z;
        byte[] bArr;
        f13 f13Var;
        ml5 ml5Var;
        boolean z2 = false;
        switch (this.a) {
            case 0:
                bundle.getClass();
                y13 y13Var = new y13(2, z23.a, u23.class, "createCredentialExceptionTypeToException", "createCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/CreateCredentialException;", 0, (byte) 0);
                a23 a23Var = (a23) this.b;
                Executor executor = a23Var.g;
                if (executor != null) {
                    q23 q23Var = a23Var.f;
                    if (q23Var != null) {
                        if (!z23.b(bundle, y13Var, executor, q23Var, a23Var.h)) {
                            int i2 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                            Intent intent = (Intent) jxd.a(bundle);
                            boolean z3 = z23.c;
                            if (i2 != z3) {
                                Log.w("CreatePublicKey", "Returned request code " + (z3 ? 1 : 0) + " does not match what was given " + i2);
                                return;
                            }
                            a2 a2Var = new a2(a23Var, (byte) 1);
                            CancellationSignal cancellationSignal = a23Var.h;
                            if (i != -1) {
                                ?? obj = new Object();
                                obj.a = new e13(yhe.a(i), (byte) 2);
                                if (i == 0) {
                                    obj.a = new d13("activity is cancelled by the user.");
                                }
                                y23 y23Var = new y23(a2Var, obj, (byte) 0);
                                CredentialProviderPlayServicesImpl.Companion.getClass();
                                if (!m33.a(cancellationSignal)) {
                                    y23Var.invoke();
                                }
                                z2 = true;
                            }
                            if (!z2) {
                                if (intent == null) {
                                    CancellationSignal cancellationSignal2 = a23Var.h;
                                    CredentialProviderPlayServicesImpl.Companion.getClass();
                                    if (!m33.a(cancellationSignal2)) {
                                        Executor executor2 = a23Var.g;
                                        if (executor2 != null) {
                                            executor2.execute(new u13(a23Var, (byte) 1));
                                            return;
                                        } else {
                                            us5.e("executor");
                                            throw null;
                                        }
                                    }
                                    return;
                                }
                                int i3 = Build.VERSION.SDK_INT;
                                if (i3 >= 34) {
                                    m13Var = u4.b("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL", intent);
                                } else {
                                    Bundle bundleExtra = intent.getBundleExtra("android.service.credentials.extra.CREATE_CREDENTIAL_RESPONSE");
                                    if (bundleExtra == null || (string = bundleExtra.getString("androidx.credentials.provider.extra.CREATE_CREDENTIAL_RESPONSE_TYPE")) == null || (bundle2 = bundleExtra.getBundle("androidx.credentials.provider.extra.CREATE_CREDENTIAL_REQUEST_DATA")) == null) {
                                        m13Var = null;
                                    } else {
                                        m13Var = fhe.a(string, bundle2);
                                    }
                                }
                                if (m13Var != null) {
                                    CancellationSignal cancellationSignal3 = a23Var.h;
                                    CredentialProviderPlayServicesImpl.Companion.getClass();
                                    if (!m33.a(cancellationSignal3)) {
                                        Executor executor3 = a23Var.g;
                                        if (executor3 != null) {
                                            executor3.execute(new kv2(a23Var, m13Var, (byte) 12));
                                            return;
                                        } else {
                                            us5.e("executor");
                                            throw null;
                                        }
                                    }
                                    return;
                                }
                                if (i3 >= 34) {
                                    a = u4.a(intent);
                                } else {
                                    int i4 = f13.a;
                                    Bundle bundleExtra2 = intent.getBundleExtra("android.service.credentials.extra.CREATE_CREDENTIAL_EXCEPTION");
                                    if (bundleExtra2 == null) {
                                        a = null;
                                    } else {
                                        String string2 = bundleExtra2.getString("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_TYPE");
                                        if (string2 != null) {
                                            a = q1e.a(bundleExtra2.getCharSequence("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_MESSAGE"), string2);
                                        } else {
                                            kr5.i("Bundle was missing exception type.");
                                            return;
                                        }
                                    }
                                }
                                CancellationSignal cancellationSignal4 = a23Var.h;
                                CredentialProviderPlayServicesImpl.Companion.getClass();
                                if (!m33.a(cancellationSignal4)) {
                                    Executor executor4 = a23Var.g;
                                    if (executor4 != null) {
                                        executor4.execute(new w13(a23Var, a, (byte) 1));
                                        return;
                                    } else {
                                        us5.e("executor");
                                        throw null;
                                    }
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    us5.e("callback");
                    throw null;
                }
                us5.e("executor");
                throw null;
            case 1:
                bundle.getClass();
                y13 y13Var2 = new y13(2, z23.a, u23.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0, (byte) 1);
                x23 x23Var = (x23) this.b;
                if (!z23.b(bundle, y13Var2, x23Var.f(), x23Var.e(), x23Var.h)) {
                    int i5 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                    Intent intent2 = (Intent) bundle.getParcelable("RESULT_DATA");
                    boolean z4 = z23.c;
                    if (i5 != z4) {
                        Log.w("BeginSignIn", "Returned request code " + (z4 ? 1 : 0) + " which  does not match what was given " + i5);
                        return;
                    }
                    a2 a2Var2 = new a2(x23Var, (byte) 2);
                    CancellationSignal cancellationSignal5 = x23Var.h;
                    if (i != -1) {
                        ?? obj2 = new Object();
                        obj2.a = new uv4(yhe.a(i), (byte) 2);
                        if (i == 0) {
                            obj2.a = new sv4("activity is cancelled by the user.");
                        }
                        y23 y23Var2 = new y23(a2Var2, obj2, (byte) 1);
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!m33.a(cancellationSignal5)) {
                            y23Var2.invoke();
                            return;
                        }
                        return;
                    }
                    try {
                        hse.a(x23Var.e);
                        yv4 d = x23Var.d(ebd.f(intent2));
                        CancellationSignal cancellationSignal6 = x23Var.h;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!m33.a(cancellationSignal6)) {
                            x23Var.f().execute(new kv2(x23Var, d, (byte) 16));
                            return;
                        }
                        return;
                    } catch (vv4 e) {
                        CancellationSignal cancellationSignal7 = x23Var.h;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!m33.a(cancellationSignal7)) {
                            x23Var.f().execute(new w23(x23Var, e, (byte) 1));
                            return;
                        }
                        return;
                    } catch (zn e2) {
                        ?? obj3 = new Object();
                        obj3.a = new uv4(e2.getMessage(), (byte) 2);
                        if (e2.getStatusCode() == 16) {
                            obj3.a = new sv4(e2.getMessage());
                        } else if (z23.b.contains(Integer.valueOf(e2.getStatusCode()))) {
                            obj3.a = new wv4(e2.getMessage());
                        }
                        CancellationSignal cancellationSignal8 = x23Var.h;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!m33.a(cancellationSignal8)) {
                            x23Var.f().execute(new kv2(x23Var, (Object) obj3, (byte) 17));
                            return;
                        }
                        return;
                    } catch (Throwable th) {
                        uv4 uv4Var = new uv4(th.getMessage(), (byte) 2);
                        CancellationSignal cancellationSignal9 = x23Var.h;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!m33.a(cancellationSignal9)) {
                            x23Var.f().execute(new kv2(x23Var, uv4Var, (byte) 15));
                            return;
                        }
                        return;
                    }
                }
                return;
            case 2:
                bundle.getClass();
                y13 y13Var3 = new y13(2, z23.a, u23.class, "createCredentialExceptionTypeToException", "createCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/CreateCredentialException;", 0, (byte) 2);
                e33 e33Var = (e33) this.b;
                Executor executor5 = e33Var.g;
                if (executor5 != null) {
                    q23 q23Var2 = e33Var.f;
                    if (q23Var2 != null) {
                        if (!z23.b(bundle, y13Var3, executor5, q23Var2, e33Var.h)) {
                            int i6 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                            Intent intent3 = (Intent) bundle.getParcelable("RESULT_DATA");
                            boolean z5 = z23.c;
                            if (i6 != z5) {
                                Log.w("CreatePublicKey", "Returned request code " + (z5 ? 1 : 0) + " does not match what was given " + i6);
                                return;
                            }
                            a2 a2Var3 = new a2(e33Var, (byte) 3);
                            CancellationSignal cancellationSignal10 = e33Var.h;
                            if (i != -1) {
                                ?? obj4 = new Object();
                                obj4.a = new e13(yhe.a(i), (byte) 2);
                                if (i == 0) {
                                    obj4.a = new d13("activity is cancelled by the user.");
                                }
                                y23 y23Var3 = new y23(a2Var3, obj4, (byte) 0);
                                CredentialProviderPlayServicesImpl.Companion.getClass();
                                if (!m33.a(cancellationSignal10)) {
                                    y23Var3.invoke();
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
                                    CancellationSignal cancellationSignal11 = e33Var.h;
                                    m33Var.getClass();
                                    if (!m33.a(cancellationSignal11)) {
                                        Executor executor6 = e33Var.g;
                                        if (executor6 != null) {
                                            executor6.execute(new c33(e33Var, (byte) 1));
                                            return;
                                        } else {
                                            us5.e("executor");
                                            throw null;
                                        }
                                    }
                                    return;
                                }
                                a09 a09Var = (a09) b1f.a(bArr, a09.CREATOR);
                                a09Var.getClass();
                                LinkedHashMap linkedHashMap = b09.a;
                                c4 c4Var = a09Var.d;
                                c4 c4Var2 = c4Var;
                                if (c4Var == null) {
                                    c4 c4Var3 = a09Var.e;
                                    c4Var2 = c4Var3;
                                    if (c4Var3 == null) {
                                        c4 c4Var4 = a09Var.f;
                                        c4Var2 = c4Var4;
                                        if (c4Var4 == null) {
                                            wtb.i("No response set.");
                                            return;
                                        }
                                    }
                                }
                                if (c4Var2 instanceof c50) {
                                    c50 c50Var = (c50) c4Var2;
                                    z44 z44Var = c50Var.a;
                                    z44Var.getClass();
                                    i1 i1Var = (i1) b09.a.get(z44Var);
                                    String str = c50Var.b;
                                    if (i1Var == null) {
                                        f13Var = new b23(new i1((byte) 26), b00.i("unknown fido gms exception - ", str));
                                    } else if (z44Var == z44.NOT_ALLOWED_ERR && str != null && ufb.f(0, 2, str, "Unable to get sync account") >= 0) {
                                        f13Var = new d13("Passkey registration was cancelled by the user.");
                                    } else {
                                        f13Var = new b23(i1Var, str);
                                    }
                                } else {
                                    f13Var = null;
                                }
                                if (f13Var != null) {
                                    CancellationSignal cancellationSignal12 = e33Var.h;
                                    CredentialProviderPlayServicesImpl.Companion.getClass();
                                    if (!m33.a(cancellationSignal12)) {
                                        Executor executor7 = e33Var.g;
                                        if (executor7 != null) {
                                            executor7.execute(new d33(e33Var, f13Var, (byte) 1));
                                            return;
                                        } else {
                                            us5.e("executor");
                                            throw null;
                                        }
                                    }
                                    return;
                                }
                                try {
                                    d23 e3 = e33.e(a09Var);
                                    CancellationSignal cancellationSignal13 = e33Var.h;
                                    CredentialProviderPlayServicesImpl.Companion.getClass();
                                    if (!m33.a(cancellationSignal13)) {
                                        Executor executor8 = e33Var.g;
                                        if (executor8 != null) {
                                            executor8.execute(new kv2(e33Var, e3, (byte) 19));
                                            return;
                                        } else {
                                            us5.e("executor");
                                            throw null;
                                        }
                                    }
                                    return;
                                } catch (JSONException e4) {
                                    CancellationSignal cancellationSignal14 = e33Var.h;
                                    CredentialProviderPlayServicesImpl.Companion.getClass();
                                    if (!m33.a(cancellationSignal14)) {
                                        Executor executor9 = e33Var.g;
                                        if (executor9 != null) {
                                            executor9.execute(new a33(e33Var, e4, (byte) 0));
                                            return;
                                        } else {
                                            us5.e("executor");
                                            throw null;
                                        }
                                    }
                                    return;
                                } catch (Throwable th2) {
                                    CancellationSignal cancellationSignal15 = e33Var.h;
                                    CredentialProviderPlayServicesImpl.Companion.getClass();
                                    if (!m33.a(cancellationSignal15)) {
                                        Executor executor10 = e33Var.g;
                                        if (executor10 != null) {
                                            executor10.execute(new b33(e33Var, th2, (byte) 0));
                                            return;
                                        } else {
                                            us5.e("executor");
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
                    us5.e("callback");
                    throw null;
                }
                us5.e("executor");
                throw null;
            case 3:
                bundle.getClass();
                y13 y13Var4 = new y13(2, z23.a, u23.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0, (byte) 3);
                j33 j33Var = (j33) this.b;
                Executor executor11 = j33Var.g;
                if (executor11 != null) {
                    q23 q23Var3 = j33Var.f;
                    if (q23Var3 != null) {
                        if (!z23.b(bundle, y13Var4, executor11, q23Var3, j33Var.h)) {
                            int i7 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                            Intent intent4 = (Intent) jxd.a(bundle);
                            Executor executor12 = j33Var.g;
                            if (executor12 != null) {
                                q23 q23Var4 = j33Var.f;
                                if (q23Var4 != null) {
                                    f0f.a(i7, i, intent4, executor12, q23Var4, j33Var.h);
                                    return;
                                } else {
                                    us5.e("callback");
                                    throw null;
                                }
                            }
                            us5.e("executor");
                            throw null;
                        }
                        return;
                    }
                    us5.e("callback");
                    throw null;
                }
                us5.e("executor");
                throw null;
            case 4:
                bundle.getClass();
                y13 y13Var5 = new y13(2, z23.a, u23.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0, (byte) 4);
                tv4 tv4Var = (tv4) this.b;
                Executor executor13 = tv4Var.g;
                if (executor13 != null) {
                    q23 q23Var5 = tv4Var.f;
                    if (q23Var5 != null) {
                        if (!z23.b(bundle, y13Var5, executor13, q23Var5, tv4Var.h)) {
                            int i8 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                            Intent intent5 = (Intent) jxd.a(bundle);
                            Executor executor14 = tv4Var.g;
                            if (executor14 != null) {
                                q23 q23Var6 = tv4Var.f;
                                if (q23Var6 != null) {
                                    f0f.a(i8, i, intent5, executor14, q23Var6, tv4Var.h);
                                    return;
                                } else {
                                    us5.e("callback");
                                    throw null;
                                }
                            }
                            us5.e("executor");
                            throw null;
                        }
                        return;
                    }
                    us5.e("callback");
                    throw null;
                }
                us5.e("executor");
                throw null;
            default:
                bq6 bq6Var = (bq6) ((WeakReference) this.b).get();
                if (bq6Var != null && bundle != null) {
                    synchronized (bq6Var.b) {
                        ty6 ty6Var = bq6Var.e;
                        IBinder binder = bundle.getBinder("android.support.v4.media.session.EXTRA_BINDER");
                        int i9 = jy6.b;
                        if (binder == null) {
                            ml5Var = null;
                        } else {
                            IInterface queryLocalInterface = binder.queryLocalInterface("android.support.v4.media.session.IMediaSession");
                            if (queryLocalInterface != null && (queryLocalInterface instanceof ml5)) {
                                ml5Var = (ml5) queryLocalInterface;
                            } else {
                                ?? obj5 = new Object();
                                obj5.a = binder;
                                ml5Var = obj5;
                            }
                        }
                        ty6Var.b(ml5Var);
                        bq6Var.e.c(zz7.b(bundle));
                        ArrayList arrayList = bq6Var.c;
                        if (bq6Var.e.a() != null) {
                            Iterator it = arrayList.iterator();
                            if (!it.hasNext()) {
                                arrayList.clear();
                            } else if (it.next() != null) {
                                wtb.o();
                            } else {
                                bq6Var.d.put(null, new yp6());
                                throw null;
                            }
                        }
                    }
                    return;
                }
                return;
        }
    }

    public z13(z23 z23Var, Handler handler, byte b) {
        super(handler);
        this.a = b;
        this.b = z23Var;
    }
}
