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
public final class w23 extends ResultReceiver {
    public final byte a;
    public final Object b;

    public w23(vq6 vq6Var) {
        super(null);
        this.a = (byte) 5;
        this.b = new WeakReference(vq6Var);
    }

    @Override
    public final void onReceiveResult(int i, Bundle bundle) {
        j23 j23Var;
        String string;
        Bundle bundle2;
        b23 a;
        boolean z;
        byte[] bArr;
        b23 b23Var;
        hm5 hm5Var;
        boolean z2 = false;
        switch (this.a) {
            case 0:
                bundle.getClass();
                v23 v23Var = new v23(2, x33.a, s33.class, "createCredentialExceptionTypeToException", "createCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/CreateCredentialException;", 0, (byte) 0);
                x23 x23Var = (x23) this.b;
                Executor executor = x23Var.g;
                if (executor != null) {
                    o33 o33Var = x23Var.f;
                    if (o33Var != null) {
                        if (!x33.b(bundle, v23Var, executor, o33Var, x23Var.h)) {
                            int i2 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                            Intent intent = (Intent) byd.a(bundle);
                            boolean z3 = x33.c;
                            if (i2 != z3) {
                                Log.w("CreatePublicKey", "Returned request code " + (z3 ? 1 : 0) + " does not match what was given " + i2);
                                return;
                            }
                            a2 a2Var = new a2(x23Var, (byte) 1);
                            CancellationSignal cancellationSignal = x23Var.h;
                            if (i != -1) {
                                ?? obj = new Object();
                                obj.a = new a23(rie.a(i), (byte) 2);
                                if (i == 0) {
                                    obj.a = new z13("activity is cancelled by the user.");
                                }
                                w33 w33Var = new w33(a2Var, obj, (byte) 0);
                                CredentialProviderPlayServicesImpl.Companion.getClass();
                                if (!k43.a(cancellationSignal)) {
                                    w33Var.invoke();
                                }
                                z2 = true;
                            }
                            if (!z2) {
                                if (intent == null) {
                                    CancellationSignal cancellationSignal2 = x23Var.h;
                                    CredentialProviderPlayServicesImpl.Companion.getClass();
                                    if (!k43.a(cancellationSignal2)) {
                                        Executor executor2 = x23Var.g;
                                        if (executor2 != null) {
                                            executor2.execute(new r23(x23Var, (byte) 1));
                                            return;
                                        } else {
                                            pt5.e("executor");
                                            throw null;
                                        }
                                    }
                                    return;
                                }
                                int i3 = Build.VERSION.SDK_INT;
                                if (i3 >= 34) {
                                    j23Var = u4.b("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL", intent);
                                } else {
                                    Bundle bundleExtra = intent.getBundleExtra("android.service.credentials.extra.CREATE_CREDENTIAL_RESPONSE");
                                    if (bundleExtra == null || (string = bundleExtra.getString("androidx.credentials.provider.extra.CREATE_CREDENTIAL_RESPONSE_TYPE")) == null || (bundle2 = bundleExtra.getBundle("androidx.credentials.provider.extra.CREATE_CREDENTIAL_REQUEST_DATA")) == null) {
                                        j23Var = null;
                                    } else {
                                        j23Var = aie.a(string, bundle2);
                                    }
                                }
                                if (j23Var != null) {
                                    CancellationSignal cancellationSignal3 = x23Var.h;
                                    CredentialProviderPlayServicesImpl.Companion.getClass();
                                    if (!k43.a(cancellationSignal3)) {
                                        Executor executor3 = x23Var.g;
                                        if (executor3 != null) {
                                            executor3.execute(new hw2(x23Var, j23Var, (byte) 13));
                                            return;
                                        } else {
                                            pt5.e("executor");
                                            throw null;
                                        }
                                    }
                                    return;
                                }
                                if (i3 >= 34) {
                                    a = u4.a(intent);
                                } else {
                                    int i4 = b23.a;
                                    Bundle bundleExtra2 = intent.getBundleExtra("android.service.credentials.extra.CREATE_CREDENTIAL_EXCEPTION");
                                    if (bundleExtra2 == null) {
                                        a = null;
                                    } else {
                                        String string2 = bundleExtra2.getString("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_TYPE");
                                        if (string2 != null) {
                                            a = k2e.a(bundleExtra2.getCharSequence("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_MESSAGE"), string2);
                                        } else {
                                            no5.i("Bundle was missing exception type.");
                                            return;
                                        }
                                    }
                                }
                                CancellationSignal cancellationSignal4 = x23Var.h;
                                CredentialProviderPlayServicesImpl.Companion.getClass();
                                if (!k43.a(cancellationSignal4)) {
                                    Executor executor4 = x23Var.g;
                                    if (executor4 != null) {
                                        executor4.execute(new t23(x23Var, a, (byte) 1));
                                        return;
                                    } else {
                                        pt5.e("executor");
                                        throw null;
                                    }
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    pt5.e("callback");
                    throw null;
                }
                pt5.e("executor");
                throw null;
            case 1:
                bundle.getClass();
                v23 v23Var2 = new v23(2, x33.a, s33.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0, (byte) 1);
                v33 v33Var = (v33) this.b;
                if (!x33.b(bundle, v23Var2, v33Var.f(), v33Var.e(), v33Var.h)) {
                    int i5 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                    Intent intent2 = (Intent) bundle.getParcelable("RESULT_DATA");
                    boolean z4 = x33.c;
                    if (i5 != z4) {
                        Log.w("BeginSignIn", "Returned request code " + (z4 ? 1 : 0) + " which  does not match what was given " + i5);
                        return;
                    }
                    a2 a2Var2 = new a2(v33Var, (byte) 2);
                    CancellationSignal cancellationSignal5 = v33Var.h;
                    if (i != -1) {
                        ?? obj2 = new Object();
                        obj2.a = new pw4(rie.a(i), (byte) 2);
                        if (i == 0) {
                            obj2.a = new nw4("activity is cancelled by the user.");
                        }
                        w33 w33Var2 = new w33(a2Var2, obj2, (byte) 1);
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!k43.a(cancellationSignal5)) {
                            w33Var2.invoke();
                            return;
                        }
                        return;
                    }
                    try {
                        yse.a(v33Var.e);
                        tw4 d = v33Var.d(rbd.f(intent2));
                        CancellationSignal cancellationSignal6 = v33Var.h;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!k43.a(cancellationSignal6)) {
                            v33Var.f().execute(new hw2(v33Var, d, (byte) 17));
                            return;
                        }
                        return;
                    } catch (bp e) {
                        ?? obj3 = new Object();
                        obj3.a = new pw4(e.getMessage(), (byte) 2);
                        if (e.getStatusCode() == 16) {
                            obj3.a = new nw4(e.getMessage());
                        } else if (x33.b.contains(Integer.valueOf(e.getStatusCode()))) {
                            obj3.a = new rw4(e.getMessage());
                        }
                        CancellationSignal cancellationSignal7 = v33Var.h;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!k43.a(cancellationSignal7)) {
                            v33Var.f().execute(new hw2(v33Var, (Object) obj3, (byte) 18));
                            return;
                        }
                        return;
                    } catch (qw4 e2) {
                        CancellationSignal cancellationSignal8 = v33Var.h;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!k43.a(cancellationSignal8)) {
                            v33Var.f().execute(new u33(v33Var, e2, (byte) 1));
                            return;
                        }
                        return;
                    } catch (Throwable th) {
                        pw4 pw4Var = new pw4(th.getMessage(), (byte) 2);
                        CancellationSignal cancellationSignal9 = v33Var.h;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!k43.a(cancellationSignal9)) {
                            v33Var.f().execute(new hw2(v33Var, pw4Var, (byte) 16));
                            return;
                        }
                        return;
                    }
                }
                return;
            case 2:
                bundle.getClass();
                v23 v23Var3 = new v23(2, x33.a, s33.class, "createCredentialExceptionTypeToException", "createCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/CreateCredentialException;", 0, (byte) 2);
                c43 c43Var = (c43) this.b;
                Executor executor5 = c43Var.g;
                if (executor5 != null) {
                    o33 o33Var2 = c43Var.f;
                    if (o33Var2 != null) {
                        if (!x33.b(bundle, v23Var3, executor5, o33Var2, c43Var.h)) {
                            int i6 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                            Intent intent3 = (Intent) bundle.getParcelable("RESULT_DATA");
                            boolean z5 = x33.c;
                            if (i6 != z5) {
                                Log.w("CreatePublicKey", "Returned request code " + (z5 ? 1 : 0) + " does not match what was given " + i6);
                                return;
                            }
                            a2 a2Var3 = new a2(c43Var, (byte) 3);
                            CancellationSignal cancellationSignal10 = c43Var.h;
                            if (i != -1) {
                                ?? obj4 = new Object();
                                obj4.a = new a23(rie.a(i), (byte) 2);
                                if (i == 0) {
                                    obj4.a = new z13("activity is cancelled by the user.");
                                }
                                w33 w33Var3 = new w33(a2Var3, obj4, (byte) 0);
                                CredentialProviderPlayServicesImpl.Companion.getClass();
                                if (!k43.a(cancellationSignal10)) {
                                    w33Var3.invoke();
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
                                    k43 k43Var = CredentialProviderPlayServicesImpl.Companion;
                                    CancellationSignal cancellationSignal11 = c43Var.h;
                                    k43Var.getClass();
                                    if (!k43.a(cancellationSignal11)) {
                                        Executor executor6 = c43Var.g;
                                        if (executor6 != null) {
                                            executor6.execute(new a43(c43Var, (byte) 1));
                                            return;
                                        } else {
                                            pt5.e("executor");
                                            throw null;
                                        }
                                    }
                                    return;
                                }
                                i09 i09Var = (i09) n1f.a(bArr, i09.CREATOR);
                                i09Var.getClass();
                                LinkedHashMap linkedHashMap = j09.a;
                                c4 c4Var = i09Var.d;
                                c4 c4Var2 = c4Var;
                                if (c4Var == null) {
                                    c4 c4Var3 = i09Var.e;
                                    c4Var2 = c4Var3;
                                    if (c4Var3 == null) {
                                        c4 c4Var4 = i09Var.f;
                                        c4Var2 = c4Var4;
                                        if (c4Var4 == null) {
                                            okb.g("No response set.");
                                            return;
                                        }
                                    }
                                }
                                if (c4Var2 instanceof c60) {
                                    c60 c60Var = (c60) c4Var2;
                                    v54 v54Var = c60Var.a;
                                    v54Var.getClass();
                                    i1 i1Var = (i1) j09.a.get(v54Var);
                                    String str = c60Var.b;
                                    if (i1Var == null) {
                                        b23Var = new y23(new i1((byte) 26), b10.i("unknown fido gms exception - ", str));
                                    } else if (v54Var == v54.NOT_ALLOWED_ERR && str != null && egb.f(0, 2, str, "Unable to get sync account") >= 0) {
                                        b23Var = new z13("Passkey registration was cancelled by the user.");
                                    } else {
                                        b23Var = new y23(i1Var, str);
                                    }
                                } else {
                                    b23Var = null;
                                }
                                if (b23Var != null) {
                                    CancellationSignal cancellationSignal12 = c43Var.h;
                                    CredentialProviderPlayServicesImpl.Companion.getClass();
                                    if (!k43.a(cancellationSignal12)) {
                                        Executor executor7 = c43Var.g;
                                        if (executor7 != null) {
                                            executor7.execute(new b43(c43Var, b23Var, (byte) 1));
                                            return;
                                        } else {
                                            pt5.e("executor");
                                            throw null;
                                        }
                                    }
                                    return;
                                }
                                try {
                                    a33 e3 = c43.e(i09Var);
                                    CancellationSignal cancellationSignal13 = c43Var.h;
                                    CredentialProviderPlayServicesImpl.Companion.getClass();
                                    if (!k43.a(cancellationSignal13)) {
                                        Executor executor8 = c43Var.g;
                                        if (executor8 != null) {
                                            executor8.execute(new hw2(c43Var, e3, (byte) 20));
                                            return;
                                        } else {
                                            pt5.e("executor");
                                            throw null;
                                        }
                                    }
                                    return;
                                } catch (JSONException e4) {
                                    CancellationSignal cancellationSignal14 = c43Var.h;
                                    CredentialProviderPlayServicesImpl.Companion.getClass();
                                    if (!k43.a(cancellationSignal14)) {
                                        Executor executor9 = c43Var.g;
                                        if (executor9 != null) {
                                            executor9.execute(new y33(c43Var, e4, (byte) 0));
                                            return;
                                        } else {
                                            pt5.e("executor");
                                            throw null;
                                        }
                                    }
                                    return;
                                } catch (Throwable th2) {
                                    CancellationSignal cancellationSignal15 = c43Var.h;
                                    CredentialProviderPlayServicesImpl.Companion.getClass();
                                    if (!k43.a(cancellationSignal15)) {
                                        Executor executor10 = c43Var.g;
                                        if (executor10 != null) {
                                            executor10.execute(new z33(c43Var, th2, (byte) 0));
                                            return;
                                        } else {
                                            pt5.e("executor");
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
                    pt5.e("callback");
                    throw null;
                }
                pt5.e("executor");
                throw null;
            case 3:
                bundle.getClass();
                v23 v23Var4 = new v23(2, x33.a, s33.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0, (byte) 3);
                h43 h43Var = (h43) this.b;
                Executor executor11 = h43Var.g;
                if (executor11 != null) {
                    o33 o33Var3 = h43Var.f;
                    if (o33Var3 != null) {
                        if (!x33.b(bundle, v23Var4, executor11, o33Var3, h43Var.h)) {
                            int i7 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                            Intent intent4 = (Intent) byd.a(bundle);
                            Executor executor12 = h43Var.g;
                            if (executor12 != null) {
                                o33 o33Var4 = h43Var.f;
                                if (o33Var4 != null) {
                                    r0f.a(i7, i, intent4, executor12, o33Var4, h43Var.h);
                                    return;
                                } else {
                                    pt5.e("callback");
                                    throw null;
                                }
                            }
                            pt5.e("executor");
                            throw null;
                        }
                        return;
                    }
                    pt5.e("callback");
                    throw null;
                }
                pt5.e("executor");
                throw null;
            case 4:
                bundle.getClass();
                v23 v23Var5 = new v23(2, x33.a, s33.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0, (byte) 4);
                ow4 ow4Var = (ow4) this.b;
                Executor executor13 = ow4Var.g;
                if (executor13 != null) {
                    o33 o33Var5 = ow4Var.f;
                    if (o33Var5 != null) {
                        if (!x33.b(bundle, v23Var5, executor13, o33Var5, ow4Var.h)) {
                            int i8 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                            Intent intent5 = (Intent) byd.a(bundle);
                            Executor executor14 = ow4Var.g;
                            if (executor14 != null) {
                                o33 o33Var6 = ow4Var.f;
                                if (o33Var6 != null) {
                                    r0f.a(i8, i, intent5, executor14, o33Var6, ow4Var.h);
                                    return;
                                } else {
                                    pt5.e("callback");
                                    throw null;
                                }
                            }
                            pt5.e("executor");
                            throw null;
                        }
                        return;
                    }
                    pt5.e("callback");
                    throw null;
                }
                pt5.e("executor");
                throw null;
            default:
                vq6 vq6Var = (vq6) ((WeakReference) this.b).get();
                if (vq6Var != null && bundle != null) {
                    synchronized (vq6Var.b) {
                        mz6 mz6Var = vq6Var.e;
                        IBinder binder = bundle.getBinder("android.support.v4.media.session.EXTRA_BINDER");
                        int i9 = cz6.b;
                        if (binder == null) {
                            hm5Var = null;
                        } else {
                            IInterface queryLocalInterface = binder.queryLocalInterface("android.support.v4.media.session.IMediaSession");
                            if (queryLocalInterface != null && (queryLocalInterface instanceof hm5)) {
                                hm5Var = (hm5) queryLocalInterface;
                            } else {
                                ?? obj5 = new Object();
                                obj5.a = binder;
                                hm5Var = obj5;
                            }
                        }
                        mz6Var.b(hm5Var);
                        vq6Var.e.c(l08.b(bundle));
                        ArrayList arrayList = vq6Var.c;
                        if (vq6Var.e.a() != null) {
                            Iterator it = arrayList.iterator();
                            if (!it.hasNext()) {
                                arrayList.clear();
                            } else if (it.next() != null) {
                                xjc.d();
                            } else {
                                vq6Var.d.put(null, new sq6());
                                throw null;
                            }
                        }
                    }
                    return;
                }
                return;
        }
    }

    public w23(x33 x33Var, Handler handler, byte b) {
        super(handler);
        this.a = b;
        this.b = x33Var;
    }
}
