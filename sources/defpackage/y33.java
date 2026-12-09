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
public final class y33 extends ResultReceiver {
    public final byte a;
    public final Object b;

    public y33(ru6 ru6Var) {
        super(null);
        this.a = (byte) 5;
        this.b = new WeakReference(ru6Var);
    }

    @Override
    public final void onReceiveResult(int i, Bundle bundle) {
        l33 l33Var;
        String string;
        Bundle bundle2;
        d33 a;
        boolean z;
        byte[] bArr;
        d33 d33Var;
        aq5 aq5Var;
        boolean z2 = false;
        switch (this.a) {
            case 0:
                bundle.getClass();
                x33 x33Var = new x33(2, y43.a, t43.class, "createCredentialExceptionTypeToException", "createCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/CreateCredentialException;", 0, (byte) 0);
                z33 z33Var = (z33) this.b;
                Executor executor = z33Var.g;
                if (executor != null) {
                    p43 p43Var = z33Var.f;
                    if (p43Var != null) {
                        if (!y43.b(bundle, x33Var, executor, p43Var, z33Var.h)) {
                            int i2 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                            Intent intent = (Intent) d4e.a(bundle);
                            boolean z3 = y43.c;
                            if (i2 != z3) {
                                Log.w("CreatePublicKey", "Returned request code " + (z3 ? 1 : 0) + " does not match what was given " + i2);
                                return;
                            }
                            a2 a2Var = new a2(z33Var, (byte) 1);
                            CancellationSignal cancellationSignal = z33Var.h;
                            if (i != -1) {
                                ?? obj = new Object();
                                obj.a = new c33(cpe.a(i), (byte) 2);
                                if (i == 0) {
                                    obj.a = new b33("activity is cancelled by the user.");
                                }
                                x43 x43Var = new x43(a2Var, obj, (byte) 0);
                                CredentialProviderPlayServicesImpl.Companion.getClass();
                                if (!m53.a(cancellationSignal)) {
                                    x43Var.invoke();
                                }
                                z2 = true;
                            }
                            if (!z2) {
                                if (intent == null) {
                                    CancellationSignal cancellationSignal2 = z33Var.h;
                                    CredentialProviderPlayServicesImpl.Companion.getClass();
                                    if (!m53.a(cancellationSignal2)) {
                                        Executor executor2 = z33Var.g;
                                        if (executor2 != null) {
                                            executor2.execute(new t33(z33Var, (byte) 1));
                                            return;
                                        } else {
                                            hx5.e("executor");
                                            throw null;
                                        }
                                    }
                                    return;
                                }
                                int i3 = Build.VERSION.SDK_INT;
                                if (i3 >= 34) {
                                    l33Var = u4.b("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL", intent);
                                } else {
                                    Bundle bundleExtra = intent.getBundleExtra("android.service.credentials.extra.CREATE_CREDENTIAL_RESPONSE");
                                    if (bundleExtra == null || (string = bundleExtra.getString("androidx.credentials.provider.extra.CREATE_CREDENTIAL_RESPONSE_TYPE")) == null || (bundle2 = bundleExtra.getBundle("androidx.credentials.provider.extra.CREATE_CREDENTIAL_REQUEST_DATA")) == null) {
                                        l33Var = null;
                                    } else {
                                        l33Var = goe.a(string, bundle2);
                                    }
                                }
                                if (l33Var != null) {
                                    CancellationSignal cancellationSignal3 = z33Var.h;
                                    CredentialProviderPlayServicesImpl.Companion.getClass();
                                    if (!m53.a(cancellationSignal3)) {
                                        Executor executor3 = z33Var.g;
                                        if (executor3 != null) {
                                            executor3.execute(new ix2(z33Var, l33Var, (byte) 12));
                                            return;
                                        } else {
                                            hx5.e("executor");
                                            throw null;
                                        }
                                    }
                                    return;
                                }
                                if (i3 >= 34) {
                                    a = u4.a(intent);
                                } else {
                                    int i4 = d33.a;
                                    Bundle bundleExtra2 = intent.getBundleExtra("android.service.credentials.extra.CREATE_CREDENTIAL_EXCEPTION");
                                    if (bundleExtra2 == null) {
                                        a = null;
                                    } else {
                                        String string2 = bundleExtra2.getString("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_TYPE");
                                        if (string2 != null) {
                                            a = rme.a(bundleExtra2.getCharSequence("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_MESSAGE"), string2);
                                        } else {
                                            jh6.j("Bundle was missing exception type.");
                                            return;
                                        }
                                    }
                                }
                                CancellationSignal cancellationSignal4 = z33Var.h;
                                CredentialProviderPlayServicesImpl.Companion.getClass();
                                if (!m53.a(cancellationSignal4)) {
                                    Executor executor4 = z33Var.g;
                                    if (executor4 != null) {
                                        executor4.execute(new v33(z33Var, a, (byte) 1));
                                        return;
                                    } else {
                                        hx5.e("executor");
                                        throw null;
                                    }
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    hx5.e("callback");
                    throw null;
                }
                hx5.e("executor");
                throw null;
            case 1:
                bundle.getClass();
                x33 x33Var2 = new x33(2, y43.a, t43.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0, (byte) 1);
                w43 w43Var = (w43) this.b;
                if (!y43.b(bundle, x33Var2, w43Var.f(), w43Var.e(), w43Var.h)) {
                    int i5 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                    Intent intent2 = (Intent) bundle.getParcelable("RESULT_DATA");
                    boolean z4 = y43.c;
                    if (i5 != z4) {
                        Log.w("BeginSignIn", "Returned request code " + (z4 ? 1 : 0) + " which  does not match what was given " + i5);
                        return;
                    }
                    a2 a2Var2 = new a2(w43Var, (byte) 2);
                    CancellationSignal cancellationSignal5 = w43Var.h;
                    if (i != -1) {
                        ?? obj2 = new Object();
                        obj2.a = new zy4(cpe.a(i), (byte) 2);
                        if (i == 0) {
                            obj2.a = new xy4("activity is cancelled by the user.");
                        }
                        x43 x43Var2 = new x43(a2Var2, obj2, (byte) 1);
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!m53.a(cancellationSignal5)) {
                            x43Var2.invoke();
                            return;
                        }
                        return;
                    }
                    try {
                        zye.a(w43Var.e);
                        dz4 d = w43Var.d(nhd.f(intent2));
                        CancellationSignal cancellationSignal6 = w43Var.h;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!m53.a(cancellationSignal6)) {
                            w43Var.f().execute(new ix2(w43Var, d, (byte) 16));
                            return;
                        }
                        return;
                    } catch (ap e) {
                        ?? obj3 = new Object();
                        obj3.a = new zy4(e.getMessage(), (byte) 2);
                        if (e.getStatusCode() == 16) {
                            obj3.a = new xy4(e.getMessage());
                        } else if (y43.b.contains(Integer.valueOf(e.getStatusCode()))) {
                            obj3.a = new bz4(e.getMessage());
                        }
                        CancellationSignal cancellationSignal7 = w43Var.h;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!m53.a(cancellationSignal7)) {
                            w43Var.f().execute(new ix2(w43Var, (Object) obj3, (byte) 17));
                            return;
                        }
                        return;
                    } catch (az4 e2) {
                        CancellationSignal cancellationSignal8 = w43Var.h;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!m53.a(cancellationSignal8)) {
                            w43Var.f().execute(new v43(w43Var, e2, (byte) 1));
                            return;
                        }
                        return;
                    } catch (Throwable th) {
                        zy4 zy4Var = new zy4(th.getMessage(), (byte) 2);
                        CancellationSignal cancellationSignal9 = w43Var.h;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!m53.a(cancellationSignal9)) {
                            w43Var.f().execute(new ix2(w43Var, zy4Var, (byte) 15));
                            return;
                        }
                        return;
                    }
                }
                return;
            case 2:
                bundle.getClass();
                x33 x33Var3 = new x33(2, y43.a, t43.class, "createCredentialExceptionTypeToException", "createCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/CreateCredentialException;", 0, (byte) 2);
                d53 d53Var = (d53) this.b;
                Executor executor5 = d53Var.g;
                if (executor5 != null) {
                    p43 p43Var2 = d53Var.f;
                    if (p43Var2 != null) {
                        if (!y43.b(bundle, x33Var3, executor5, p43Var2, d53Var.h)) {
                            int i6 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                            Intent intent3 = (Intent) bundle.getParcelable("RESULT_DATA");
                            boolean z5 = y43.c;
                            if (i6 != z5) {
                                Log.w("CreatePublicKey", "Returned request code " + (z5 ? 1 : 0) + " does not match what was given " + i6);
                                return;
                            }
                            a2 a2Var3 = new a2(d53Var, (byte) 3);
                            CancellationSignal cancellationSignal10 = d53Var.h;
                            if (i != -1) {
                                ?? obj4 = new Object();
                                obj4.a = new c33(cpe.a(i), (byte) 2);
                                if (i == 0) {
                                    obj4.a = new b33("activity is cancelled by the user.");
                                }
                                x43 x43Var3 = new x43(a2Var3, obj4, (byte) 0);
                                CredentialProviderPlayServicesImpl.Companion.getClass();
                                if (!m53.a(cancellationSignal10)) {
                                    x43Var3.invoke();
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
                                    m53 m53Var = CredentialProviderPlayServicesImpl.Companion;
                                    CancellationSignal cancellationSignal11 = d53Var.h;
                                    m53Var.getClass();
                                    if (!m53.a(cancellationSignal11)) {
                                        Executor executor6 = d53Var.g;
                                        if (executor6 != null) {
                                            executor6.execute(new b53(d53Var, (byte) 1));
                                            return;
                                        } else {
                                            hx5.e("executor");
                                            throw null;
                                        }
                                    }
                                    return;
                                }
                                e69 e69Var = (e69) s7f.a(bArr, e69.CREATOR);
                                e69Var.getClass();
                                LinkedHashMap linkedHashMap = f69.a;
                                c4 c4Var = e69Var.d;
                                c4 c4Var2 = c4Var;
                                if (c4Var == null) {
                                    c4 c4Var3 = e69Var.e;
                                    c4Var2 = c4Var3;
                                    if (c4Var3 == null) {
                                        c4 c4Var4 = e69Var.f;
                                        c4Var2 = c4Var4;
                                        if (c4Var4 == null) {
                                            bqb.d("No response set.");
                                            return;
                                        }
                                    }
                                }
                                if (c4Var2 instanceof k60) {
                                    k60 k60Var = (k60) c4Var2;
                                    a74 a74Var = k60Var.a;
                                    a74Var.getClass();
                                    i1 i1Var = (i1) f69.a.get(a74Var);
                                    String str = k60Var.b;
                                    if (i1Var == null) {
                                        d33Var = new a43(new i1((byte) 26), k10.i("unknown fido gms exception - ", str));
                                    } else if (a74Var == a74.NOT_ALLOWED_ERR && str != null && rlb.f(0, 2, str, "Unable to get sync account") >= 0) {
                                        d33Var = new b33("Passkey registration was cancelled by the user.");
                                    } else {
                                        d33Var = new a43(i1Var, str);
                                    }
                                } else {
                                    d33Var = null;
                                }
                                if (d33Var != null) {
                                    CancellationSignal cancellationSignal12 = d53Var.h;
                                    CredentialProviderPlayServicesImpl.Companion.getClass();
                                    if (!m53.a(cancellationSignal12)) {
                                        Executor executor7 = d53Var.g;
                                        if (executor7 != null) {
                                            executor7.execute(new c53(d53Var, d33Var, (byte) 1));
                                            return;
                                        } else {
                                            hx5.e("executor");
                                            throw null;
                                        }
                                    }
                                    return;
                                }
                                try {
                                    c43 e3 = d53.e(e69Var);
                                    CancellationSignal cancellationSignal13 = d53Var.h;
                                    CredentialProviderPlayServicesImpl.Companion.getClass();
                                    if (!m53.a(cancellationSignal13)) {
                                        Executor executor8 = d53Var.g;
                                        if (executor8 != null) {
                                            executor8.execute(new ix2(d53Var, e3, (byte) 19));
                                            return;
                                        } else {
                                            hx5.e("executor");
                                            throw null;
                                        }
                                    }
                                    return;
                                } catch (JSONException e4) {
                                    CancellationSignal cancellationSignal14 = d53Var.h;
                                    CredentialProviderPlayServicesImpl.Companion.getClass();
                                    if (!m53.a(cancellationSignal14)) {
                                        Executor executor9 = d53Var.g;
                                        if (executor9 != null) {
                                            executor9.execute(new z43(d53Var, e4, (byte) 0));
                                            return;
                                        } else {
                                            hx5.e("executor");
                                            throw null;
                                        }
                                    }
                                    return;
                                } catch (Throwable th2) {
                                    CancellationSignal cancellationSignal15 = d53Var.h;
                                    CredentialProviderPlayServicesImpl.Companion.getClass();
                                    if (!m53.a(cancellationSignal15)) {
                                        Executor executor10 = d53Var.g;
                                        if (executor10 != null) {
                                            executor10.execute(new a53(d53Var, th2, (byte) 0));
                                            return;
                                        } else {
                                            hx5.e("executor");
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
                    hx5.e("callback");
                    throw null;
                }
                hx5.e("executor");
                throw null;
            case 3:
                bundle.getClass();
                x33 x33Var4 = new x33(2, y43.a, t43.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0, (byte) 3);
                j53 j53Var = (j53) this.b;
                Executor executor11 = j53Var.g;
                if (executor11 != null) {
                    p43 p43Var3 = j53Var.f;
                    if (p43Var3 != null) {
                        if (!y43.b(bundle, x33Var4, executor11, p43Var3, j53Var.h)) {
                            int i7 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                            Intent intent4 = (Intent) d4e.a(bundle);
                            Executor executor12 = j53Var.g;
                            if (executor12 != null) {
                                p43 p43Var4 = j53Var.f;
                                if (p43Var4 != null) {
                                    c7f.a(i7, i, intent4, executor12, p43Var4, j53Var.h);
                                    return;
                                } else {
                                    hx5.e("callback");
                                    throw null;
                                }
                            }
                            hx5.e("executor");
                            throw null;
                        }
                        return;
                    }
                    hx5.e("callback");
                    throw null;
                }
                hx5.e("executor");
                throw null;
            case 4:
                bundle.getClass();
                x33 x33Var5 = new x33(2, y43.a, t43.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0, (byte) 4);
                yy4 yy4Var = (yy4) this.b;
                Executor executor13 = yy4Var.g;
                if (executor13 != null) {
                    p43 p43Var5 = yy4Var.f;
                    if (p43Var5 != null) {
                        if (!y43.b(bundle, x33Var5, executor13, p43Var5, yy4Var.h)) {
                            int i8 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                            Intent intent5 = (Intent) d4e.a(bundle);
                            Executor executor14 = yy4Var.g;
                            if (executor14 != null) {
                                p43 p43Var6 = yy4Var.f;
                                if (p43Var6 != null) {
                                    c7f.a(i8, i, intent5, executor14, p43Var6, yy4Var.h);
                                    return;
                                } else {
                                    hx5.e("callback");
                                    throw null;
                                }
                            }
                            hx5.e("executor");
                            throw null;
                        }
                        return;
                    }
                    hx5.e("callback");
                    throw null;
                }
                hx5.e("executor");
                throw null;
            default:
                ru6 ru6Var = (ru6) ((WeakReference) this.b).get();
                if (ru6Var != null && bundle != null) {
                    synchronized (ru6Var.b) {
                        h37 h37Var = ru6Var.e;
                        IBinder binder = bundle.getBinder("android.support.v4.media.session.EXTRA_BINDER");
                        int i9 = x27.b;
                        if (binder == null) {
                            aq5Var = null;
                        } else {
                            IInterface queryLocalInterface = binder.queryLocalInterface("android.support.v4.media.session.IMediaSession");
                            if (queryLocalInterface != null && (queryLocalInterface instanceof aq5)) {
                                aq5Var = (aq5) queryLocalInterface;
                            } else {
                                ?? obj5 = new Object();
                                obj5.a = binder;
                                aq5Var = obj5;
                            }
                        }
                        h37Var.b(aq5Var);
                        ru6Var.e.c(x58.b(bundle));
                        ArrayList arrayList = ru6Var.c;
                        if (ru6Var.e.a() != null) {
                            Iterator it = arrayList.iterator();
                            if (!it.hasNext()) {
                                arrayList.clear();
                            } else if (it.next() != null) {
                                ffc.d();
                            } else {
                                ru6Var.d.put(null, new ou6());
                                throw null;
                            }
                        }
                    }
                    return;
                }
                return;
        }
    }

    public y33(y43 y43Var, Handler handler, byte b) {
        super(handler);
        this.a = b;
        this.b = y43Var;
    }
}
