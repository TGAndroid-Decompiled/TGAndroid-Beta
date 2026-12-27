package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.play.core.integrity.IntegrityManager;
import com.google.android.play.core.integrity.IntegrityManagerFactory;
import com.google.android.play.core.integrity.IntegrityTokenRequest;
import com.google.android.play.core.integrity.IntegrityTokenResponse;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.messenger.BackupAgent;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.b;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.ExternalActionActivity;
import org.telegram.ui.LaunchActivity;
public final class xu6 extends e implements a38 {
    public static final short G0;
    public int A0;
    public int B0;
    public int C0;
    public int D0;
    public boolean E0;
    public mr6 F0;
    public boolean H;
    public boolean I;
    public byte J;
    public String K;
    public Bundle L;
    public TLRPC.TL_auth_sentCode M;
    public boolean N;
    public final AnimatorSet[] O;
    public AnimatorSet P;
    public x6e Q;
    public qy4 R;
    public sh8 S;
    public int T;
    public final boolean[] U;
    public df V;
    public ub1 W;
    public nu6 X;
    public ImageView Y;
    public RadialProgressView Z;
    public int a;
    public ImageView a0;
    public final h6b[] b;
    public re9 b0;
    public da3 c;
    public LinearLayout c0;
    public ValueAnimator d;
    public af6 d0;
    public boolean e;
    public boolean e0;
    public boolean f;
    public mu6 f0;
    public boolean g0;
    public Dialog h;
    public boolean h0;
    public int i0;
    public Runnable j0;
    public kn3 k0;
    public TextView l0;
    public boolean m0;
    public Dialog n;
    public boolean n0;
    public final boolean[] o0;
    public final Runnable[] p0;
    public final boolean[] q0;
    public final ArrayList r;
    public boolean r0;
    public final ArrayList s;
    public Space s0;
    public View t0;
    public boolean u0;
    public boolean v0;
    public boolean w;
    public c56 w0;
    public boolean x;
    public boolean x0;
    public boolean y;
    public TLRPC.TL_help_termsOfService y0;
    public int z0;

    static {
        short s;
        if (pxa.o() <= 1) {
            s = 150;
        } else {
            s = 100;
        }
        G0 = s;
    }

    public xu6(int i) {
        super(null);
        this.b = new h6b[19];
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.w = true;
        this.x = true;
        this.H = true;
        this.I = false;
        this.J = (byte) 0;
        this.O = new AnimatorSet[2];
        this.U = new boolean[]{true, false};
        this.e0 = false;
        this.o0 = new boolean[2];
        this.p0 = new Runnable[2];
        this.q0 = new boolean[2];
        this.currentAccount = i;
        this.y = true;
    }

    public static int A1(xu6 xu6Var) {
        return xu6Var.currentAccount;
    }

    public static void B1(ImageView imageView, int i, int i2, PorterDuff.Mode mode) {
        if (imageView != null) {
            if (i != i2 || imageView.getColorFilter() == null) {
                imageView.setColorFilter(new PorterDuffColorFilter(i, mode));
            }
        }
    }

    public static void C1(ImageView imageView, int i, int i2) {
        if (imageView != null) {
            Drawable background = imageView.getBackground();
            if (background == null) {
                imageView.setBackground(ord.d0(i, 1, -1));
            } else if (i != i2) {
                ord.G1(background, i, true);
            }
        }
    }

    public static String E1(Exception exc) {
        if (exc == null) {
            return "NULL";
        }
        String simpleName = exc.getClass().getSimpleName();
        if (exc.getMessage() != null) {
            if (simpleName.length() > 0) {
                simpleName = simpleName.concat(" ");
            }
            simpleName = simpleName + exc.getMessage();
        }
        return simpleName.toUpperCase().replaceAll(" ", "_");
    }

    public static int N0(xu6 xu6Var) {
        return xu6Var.currentAccount;
    }

    public static Bundle N1(int i, boolean z) {
        String str;
        try {
            Bundle bundle = new Bundle();
            Context context = a.b;
            if (z) {
                str = "_" + i;
            } else {
                str = "";
            }
            for (Map.Entry<String, ?> entry : context.getSharedPreferences("logininfo2".concat(str), 0).getAll().entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                String[] split = key.split("_\\|_");
                if (split.length == 1) {
                    if (value instanceof String) {
                        bundle.putString(key, (String) value);
                    } else if (value instanceof Integer) {
                        bundle.putInt(key, ((Integer) value).intValue());
                    } else if (value instanceof Boolean) {
                        bundle.putBoolean(key, ((Boolean) value).booleanValue());
                    }
                } else if (split.length == 2) {
                    Bundle bundle2 = bundle.getBundle(split[0]);
                    if (bundle2 == null) {
                        bundle2 = new Bundle();
                        bundle.putBundle(split[0], bundle2);
                    }
                    if (value instanceof String) {
                        bundle2.putString(split[1], (String) value);
                    } else if (value instanceof Integer) {
                        bundle2.putInt(split[1], ((Integer) value).intValue());
                    } else if (value instanceof Boolean) {
                        bundle2.putBoolean(split[1], ((Boolean) value).booleanValue());
                    }
                }
            }
            return bundle;
        } catch (Exception e) {
            mk4.g(e, true);
            return null;
        }
    }

    public static void Q1(e eVar, String str, t63 t63Var, boolean z) {
        List list;
        if (eVar != null && eVar.getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
            df dfVar = alertDialog$Builder.a;
            if (z) {
                dfVar.V = qo6.M0(2131745632, null);
                dfVar.X = qo6.M0(2131753679, "BannedPhoneNumber");
            } else if (t63Var != null && (list = (List) t63Var.c) != null && !list.isEmpty() && ((w23) t63Var.b) != null) {
                int i = Integer.MAX_VALUE;
                for (String str2 : (List) t63Var.c) {
                    int length = str2.replace(" ", "").length();
                    if (length < i) {
                        i = length;
                    }
                }
                if (wn8.i(str, false).length() - ((w23) t63Var.b).c.length() < i) {
                    dfVar.V = qo6.M0(2131742203, null);
                    dfVar.X = an.X2(qo6.a0("ShortNumberInfo", null, 2131744912, ((w23) t63Var.b).a, (String) t63Var.d));
                } else {
                    dfVar.V = qo6.M0(2131745632, null);
                    dfVar.X = qo6.M0(2131748821, null);
                }
            } else {
                dfVar.V = qo6.M0(2131745632, null);
                dfVar.X = qo6.M0(2131748821, null);
            }
            alertDialog$Builder.h(qo6.M0(2131753016, "BotHelp"), new vi(str, eVar, z));
            alertDialog$Builder.j(qo6.M0(2131747396, "OK"), null);
            eVar.showDialog(dfVar);
        }
    }

    public static void U1(View view, boolean z) {
        try {
            view.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        an.F3(3.5f, view, null);
        if (z && (view instanceof wa8)) {
            Runnable runnable = (Runnable) view.getTag(2131296715);
            if (runnable != null) {
                view.removeCallbacks(runnable);
            }
            wa8 wa8Var = (wa8) view;
            AtomicReference atomicReference = new AtomicReference();
            EditText attachedEditText = wa8Var.getAttachedEditText();
            f10 f10Var = new f10(attachedEditText, atomicReference, false, (byte) 5);
            wa8Var.a(1.0f);
            oi5 oi5Var = new oi5(wa8Var, view, attachedEditText, f10Var, (byte) 14);
            atomicReference.set(oi5Var);
            view.postDelayed(oi5Var, 2000L);
            view.setTag(2131296715, oi5Var);
            if (attachedEditText != null) {
                attachedEditText.addTextChangedListener(f10Var);
            }
        }
    }

    public static void X1(Bundle bundle, SharedPreferences.Editor editor, String str) {
        for (String str2 : bundle.keySet()) {
            Object obj = bundle.get(str2);
            if (obj instanceof String) {
                if (str != null) {
                    editor.putString(qz6.n(str, "_|_", str2), (String) obj);
                } else {
                    editor.putString(str2, (String) obj);
                }
            } else if (obj instanceof Integer) {
                if (str != null) {
                    editor.putInt(qz6.n(str, "_|_", str2), ((Integer) obj).intValue());
                } else {
                    editor.putInt(str2, ((Integer) obj).intValue());
                }
            } else if (obj instanceof Boolean) {
                if (str != null) {
                    editor.putBoolean(qz6.n(str, "_|_", str2), ((Boolean) obj).booleanValue());
                } else {
                    editor.putBoolean(str2, ((Boolean) obj).booleanValue());
                }
            } else if (obj instanceof Bundle) {
                X1((Bundle) obj, editor, str2);
            }
        }
    }

    public final void D1() {
        String str;
        Context context = a.b;
        if (this.y) {
            str = "_" + this.currentAccount;
        } else {
            str = "";
        }
        SharedPreferences.Editor edit = context.getSharedPreferences("logininfo2".concat(str), 0).edit();
        edit.clear();
        edit.commit();
    }

    public final void F1(final Bundle bundle, final TLRPC.auth_SentCode auth_sentcode, boolean z) {
        if (auth_sentcode instanceof TLRPC.TL_auth_sentCodePaymentRequired) {
            TLRPC.TL_auth_sentCodePaymentRequired tL_auth_sentCodePaymentRequired = (TLRPC.TL_auth_sentCodePaymentRequired) auth_sentcode;
            bundle.putString("product", tL_auth_sentCodePaymentRequired.store_product);
            bundle.putString("phoneHash", tL_auth_sentCodePaymentRequired.phone_code_hash);
            bundle.putString("support_email_address", tL_auth_sentCodePaymentRequired.support_email_address);
            bundle.putString("support_email_subject", tL_auth_sentCodePaymentRequired.support_email_subject);
            bundle.putString("currency", tL_auth_sentCodePaymentRequired.currency);
            bundle.putInt("premium_days", tL_auth_sentCodePaymentRequired.premium_days);
            bundle.putLong("amount", tL_auth_sentCodePaymentRequired.amount);
            a2(18, true, bundle, true);
            return;
        }
        TLRPC.auth_SentCodeType auth_sentcodetype = auth_sentcode.type;
        if ((auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeFirebaseSms) && !auth_sentcodetype.verifiedFirebase && !this.x0) {
            if (b.b.hasServices()) {
                TLRPC.TL_auth_sentCodeTypeFirebaseSms tL_auth_sentCodeTypeFirebaseSms = (TLRPC.TL_auth_sentCodeTypeFirebaseSms) auth_sentcode.type;
                R1(0, true);
                this.x0 = true;
                String string = bundle.getString("phoneFormated");
                if (tL_auth_sentCodeTypeFirebaseSms.play_integrity_nonce != null) {
                    IntegrityManager create = IntegrityManagerFactory.create(getParentActivity());
                    String str = new String(Base64.encode(tL_auth_sentCodeTypeFirebaseSms.play_integrity_nonce, 8));
                    mk4.b("getting classic integrity with nonce = ".concat(str));
                    create.requestIntegrityToken(IntegrityTokenRequest.builder().setNonce(str).setCloudProjectNumber(tL_auth_sentCodeTypeFirebaseSms.play_integrity_project_id).build()).addOnSuccessListener(new pr6(this, bundle, auth_sentcode, string, z)).addOnFailureListener(new OnFailureListener(this) {
                        public final xu6 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onFailure(Exception exc) {
                            byte b = r4;
                            TLRPC.auth_SentCode auth_sentcode2 = auth_sentcode;
                            Bundle bundle2 = bundle;
                            xu6 xu6Var = this.b;
                            switch (b) {
                                case 0:
                                    String str2 = "PLAYINTEGRITY_EXCEPTION_" + xu6.E1(exc);
                                    mk4.e("{" + str2 + "} Resend firebase sms because integrity threw error", exc);
                                    xu6Var.Y1(bundle2, auth_sentcode2, str2);
                                    return;
                                default:
                                    mk4.g(exc, true);
                                    String str3 = "SAFETYNET_EXCEPTION_" + xu6.E1(exc);
                                    mk4.b("{" + str3 + "} Resend firebase sms because of safetynet exception");
                                    xu6Var.Y1(bundle2, auth_sentcode2, str3);
                                    return;
                            }
                        }
                    });
                    return;
                }
                vb5 vb5Var = new vb5(a.b, kaa.a, (wp) null, new zn2((byte) 14));
                byte[] bArr = auth_sentcode.type.nonce;
                String str2 = a41.f;
                xdf xdfVar = vb5Var.i;
                mcg mcgVar = new mcg(xdfVar, bArr, str2);
                xdfVar.b.d(0, mcgVar);
                gof.a(mcgVar, new g9a(new Object(), (byte) 19)).addOnSuccessListener(new pr6(this, string, auth_sentcode, bundle, z)).addOnFailureListener(new OnFailureListener(this) {
                    public final xu6 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onFailure(Exception exc) {
                        byte b = r4;
                        TLRPC.auth_SentCode auth_sentcode2 = auth_sentcode;
                        Bundle bundle2 = bundle;
                        xu6 xu6Var = this.b;
                        switch (b) {
                            case 0:
                                String str22 = "PLAYINTEGRITY_EXCEPTION_" + xu6.E1(exc);
                                mk4.e("{" + str22 + "} Resend firebase sms because integrity threw error", exc);
                                xu6Var.Y1(bundle2, auth_sentcode2, str22);
                                return;
                            default:
                                mk4.g(exc, true);
                                String str3 = "SAFETYNET_EXCEPTION_" + xu6.E1(exc);
                                mk4.b("{" + str3 + "} Resend firebase sms because of safetynet exception");
                                xu6Var.Y1(bundle2, auth_sentcode2, str3);
                                return;
                        }
                    }
                });
                return;
            }
            mk4.b("{GOOGLE_PLAY_SERVICES_NOT_AVAILABLE} Resend firebase sms because firebase is not available");
            Y1(bundle, auth_sentcode, "GOOGLE_PLAY_SERVICES_NOT_AVAILABLE");
            return;
        }
        bundle.putString("phoneHash", auth_sentcode.phone_code_hash);
        hic hicVar = auth_sentcode.next_type;
        if (hicVar == hic.codeTypeCall) {
            bundle.putInt("nextType", 4);
        } else if (hicVar == hic.codeTypeFlashCall) {
            bundle.putInt("nextType", 3);
        } else if (hicVar == hic.codeTypeSms) {
            bundle.putInt("nextType", 2);
        } else if (hicVar == hic.codeTypeMissedCall) {
            bundle.putInt("nextType", 11);
        } else if (hicVar == hic.codeTypeFragmentSms) {
            bundle.putInt("nextType", 15);
        }
        if (auth_sentcode.type instanceof TLRPC.TL_auth_sentCodeTypeApp) {
            bundle.putInt("type", 1);
            bundle.putInt("length", auth_sentcode.type.length);
            a2(1, z, bundle, false);
            return;
        }
        int i = auth_sentcode.timeout;
        if (i == 0) {
            boolean z2 = a41.a;
            i = 60;
            auth_sentcode.timeout = 60;
        }
        bundle.putInt("timeout", i * 1000);
        TLRPC.auth_SentCodeType auth_sentcodetype2 = auth_sentcode.type;
        if (auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeCall) {
            bundle.putInt("type", 4);
            bundle.putInt("length", auth_sentcode.type.length);
            a2(4, z, bundle, false);
        } else if (auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeFlashCall) {
            bundle.putInt("type", 3);
            bundle.putString("pattern", auth_sentcode.type.pattern);
            a2(3, z, bundle, false);
        } else if (!(auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeSms) && !(auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeFirebaseSms)) {
            if (auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeFragmentSms) {
                bundle.putInt("type", 15);
                bundle.putString("url", auth_sentcode.type.url);
                bundle.putInt("length", auth_sentcode.type.length);
                a2(15, z, bundle, false);
            } else if (auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeMissedCall) {
                bundle.putInt("type", 11);
                bundle.putInt("length", auth_sentcode.type.length);
                bundle.putString("prefix", auth_sentcode.type.prefix);
                a2(11, z, bundle, false);
            } else if (auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeSetUpEmailRequired) {
                bundle.putBoolean("googleSignInAllowed", auth_sentcodetype2.google_signin_allowed);
                a2(12, z, bundle, false);
            } else if (auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeEmailCode) {
                bundle.putBoolean("googleSignInAllowed", auth_sentcodetype2.google_signin_allowed);
                bundle.putString("emailPattern", auth_sentcode.type.email_pattern);
                bundle.putInt("length", auth_sentcode.type.length);
                bundle.putInt("nextPhoneLoginDate", auth_sentcode.type.next_phone_login_date);
                bundle.putInt("resetAvailablePeriod", auth_sentcode.type.reset_available_period);
                bundle.putInt("resetPendingDate", auth_sentcode.type.reset_pending_date);
                a2(14, z, bundle, false);
            } else if (auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeSmsWord) {
                String str3 = auth_sentcodetype2.beginning;
                if (str3 != null) {
                    bundle.putString("beginning", str3);
                }
                a2(16, z, bundle, false);
            } else if (auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeSmsPhrase) {
                String str4 = auth_sentcodetype2.beginning;
                if (str4 != null) {
                    bundle.putString("beginning", str4);
                }
                a2(17, z, bundle, false);
            }
        } else {
            bundle.putInt("type", 2);
            bundle.putInt("length", auth_sentcode.type.length);
            bundle.putBoolean("firebase", auth_sentcode.type instanceof TLRPC.TL_auth_sentCodeTypeFirebaseSms);
            a2(2, z, bundle, false);
        }
    }

    public final HashSet G1() {
        List<SubscriptionInfo> list;
        HashSet hashSet = new HashSet();
        try {
            String line1Number = ((TelephonyManager) a.b.getSystemService("phone")).getLine1Number();
            if (!TextUtils.isEmpty(line1Number)) {
                hashSet.add(line1Number);
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
        try {
            SubscriptionManager from = SubscriptionManager.from(getParentActivity());
            int i = Build.VERSION.SDK_INT;
            if (i >= 30) {
                list = from.getCompleteActiveSubscriptionInfoList();
            } else {
                list = null;
            }
            if ((list == null || list.isEmpty()) && i >= 28) {
                list = from.getAccessibleSubscriptionInfoList();
            }
            if (list == null || list.isEmpty()) {
                list = from.getActiveSubscriptionInfoList();
            }
            if (list != null) {
                for (int i2 = 0; i2 < list.size(); i2++) {
                    String number = list.get(i2).getNumber();
                    if (!TextUtils.isEmpty(number)) {
                        hashSet.add(number);
                    }
                }
            }
        } catch (Exception e2) {
            mk4.g(e2, true);
        }
        return hashSet;
    }

    public final boolean H1() {
        if (this.b[this.a].a() && !an.E1()) {
            return true;
        }
        return false;
    }

    public final boolean I1() {
        if (this.J == 4 && !getConnectionsManager().isTestBackend()) {
            return true;
        }
        return false;
    }

    public final void J1(Bundle bundle, TLRPC.auth_SentCode auth_sentcode, String str, boolean z, IntegrityTokenResponse integrityTokenResponse) {
        String str2 = integrityTokenResponse.token();
        if (str2 == null) {
            mk4.b("Resend firebase sms because integrity token = null");
            Y1(bundle, auth_sentcode, "PLAYINTEGRITY_TOKEN_NULL");
            return;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.phone_number = str;
        tLMethod.phone_code_hash = auth_sentcode.phone_code_hash;
        tLMethod.play_integrity_token = str2;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new sr6((byte) 1, this, bundle, auth_sentcode, z), 10);
    }

    public final void K1(String str, TLRPC.auth_SentCode auth_sentcode, Bundle bundle, boolean z, laa laaVar) {
        String str2;
        xu6 xu6Var;
        boolean optBoolean;
        boolean optBoolean2;
        ygf ygfVar = ((bjh) ((qv9) laaVar.a)).b;
        if (ygfVar == null) {
            str2 = null;
        } else {
            str2 = ygfVar.a;
        }
        if (str2 != null) {
            ?? tLMethod = new TLMethod();
            tLMethod.phone_number = str;
            tLMethod.phone_code_hash = auth_sentcode.phone_code_hash;
            tLMethod.safety_net_token = str2;
            String[] split = str2.split("\\.");
            if (split.length > 0) {
                try {
                    xu6Var = null;
                    JSONObject jSONObject = new JSONObject(new String(Base64.decode(split[1].getBytes(StandardCharsets.UTF_8), 0)));
                    optBoolean = jSONObject.optBoolean("basicIntegrity");
                    optBoolean2 = jSONObject.optBoolean("ctsProfileMatch");
                } catch (JSONException e) {
                    e = e;
                    xu6Var = this;
                }
                try {
                    if (optBoolean) {
                        if (optBoolean2) {
                            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new sr6((byte) 0, this, bundle, auth_sentcode, z), 10);
                            return;
                        } else if (!optBoolean2) {
                            mk4.b("{SAFETYNET_CTSPROFILEMATCH_FALSE} Resend firebase sms because ctsProfileMatch = false");
                            Y1(bundle, auth_sentcode, "SAFETYNET_CTSPROFILEMATCH_FALSE");
                            return;
                        } else {
                            return;
                        }
                    } else if (!optBoolean2) {
                        mk4.b("{SAFETYNET_BASICINTEGRITY_CTSPROFILEMATCH_FALSE} Resend firebase sms because ctsProfileMatch = false and basicIntegrity = false");
                        Y1(bundle, auth_sentcode, "SAFETYNET_BASICINTEGRITY_CTSPROFILEMATCH_FALSE");
                        return;
                    } else {
                        mk4.b("{SAFETYNET_BASICINTEGRITY_FALSE} Resend firebase sms because basicIntegrity = false");
                        Y1(bundle, auth_sentcode, "SAFETYNET_BASICINTEGRITY_FALSE");
                        return;
                    }
                } catch (JSONException e2) {
                    e = e2;
                    mk4.g(e, true);
                    mk4.b("{SAFETYNET_JSON_EXCEPTION} Resend firebase sms because of exception");
                    xu6Var.Y1(bundle, auth_sentcode, "SAFETYNET_JSON_EXCEPTION");
                    return;
                }
            }
            mk4.b("{SAFETYNET_CANT_SPLIT} Resend firebase sms because can't split JWS token");
            Y1(bundle, auth_sentcode, "SAFETYNET_CANT_SPLIT");
            return;
        }
        mk4.b("{SAFETYNET_NULL_JWS} Resend firebase sms because JWS = null");
        Y1(bundle, auth_sentcode, "SAFETYNET_NULL_JWS");
    }

    public final void L1(TLRPC.TL_error tL_error, String str, String str2, String str3) {
        O1(false, true);
        if (tL_error == null) {
            if (str != null && str2 != null && str3 != null) {
                Bundle bundle = new Bundle();
                bundle.putString("phoneFormated", str);
                bundle.putString("phoneHash", str2);
                bundle.putString("code", str3);
                a2(5, true, bundle, false);
                return;
            }
            a2(0, true, null, true);
        } else if (tL_error.text.equals("2FA_RECENT_CONFIRM")) {
            P1(qo6.M0(2131745632, null), qo6.M0(2131745676, "ResetAccountCancelledAlert"));
        } else if (tL_error.text.startsWith("2FA_CONFIRM_WAIT_")) {
            Bundle bundle2 = new Bundle();
            bundle2.putString("phoneFormated", str);
            bundle2.putString("phoneHash", str2);
            bundle2.putString("code", str3);
            bundle2.putInt("startTime", ConnectionsManager.getInstance(this.currentAccount).getCurrentTime());
            bundle2.putInt("waitTime", Utilities.z(tL_error.text.replace("2FA_CONFIRM_WAIT_", "")).intValue());
            a2(8, true, bundle2, false);
        } else {
            P1(qo6.M0(2131745632, null), tL_error.text);
        }
    }

    public final void M1(String str, String str2, String str3) {
        R1(0, true);
        ?? tLMethod = new TLMethod();
        tLMethod.reason = "Forgot password";
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new rw0(this, str, str2, str3), 10);
    }

    public final void O1(boolean z, boolean z2) {
        df dfVar;
        if (this.T != 0) {
            if (z) {
                ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.T, true);
            }
            this.T = 0;
        }
        byte b = this.J;
        if ((b == 1 || b == 4) && (dfVar = this.V) != null) {
            dfVar.dismiss();
            this.V = null;
        }
        c2(false, z2, false);
    }

    public final void P1(String str, String str2) {
        if (str2 != null && getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            df dfVar = alertDialog$Builder.a;
            dfVar.V = str;
            dfVar.X = str2;
            alertDialog$Builder.j(qo6.M0(2131747396, "OK"), null);
            showDialog(dfVar);
        }
    }

    public final void R1(int i, boolean z) {
        byte b = this.J;
        if ((b == 1 || b == 4) && i == 0) {
            if (this.V == null && getParentActivity() != null && !getParentActivity().isFinishing()) {
                df dfVar = new df(3, null, getParentActivity());
                this.V = dfVar;
                dfVar.m0 = false;
                dfVar.show();
                return;
            }
            return;
        }
        this.T = i;
        c2(true, z, false);
    }

    public final void S1(TLRPC.TL_auth_authorization tL_auth_authorization, boolean z) {
        kq7.w1(this.currentAccount).O();
        ConnectionsManager.getInstance(this.currentAccount).setUserId(tL_auth_authorization.user.id);
        mfe.h(this.currentAccount).b();
        kq7.w1(this.currentAccount).O();
        mfe.h(this.currentAccount).Y = this.H;
        mfe.h(this.currentAccount).v(tL_auth_authorization.user);
        mfe.h(this.currentAccount).u(true);
        at7 b0 = at7.b0(this.currentAccount);
        b0.a.b(new zr7(b0, true, (byte) 1));
        ArrayList arrayList = new ArrayList();
        arrayList.add(tL_auth_authorization.user);
        at7.b0(this.currentAccount).r1(arrayList, null, true, true);
        kq7.w1(this.currentAccount).p4(tL_auth_authorization.user, false, false);
        b03 r = b03.r(this.currentAccount);
        r.a = null;
        Utilities.e.b(new gz2(r, (byte) 0));
        Utilities.d.b(new xn7(kq7.w1(this.currentAccount), (byte) 10));
        ConnectionsManager.getInstance(this.currentAccount).updateDcSettings();
        c4b n = c4b.n(this.currentAccount);
        boolean z2 = this.v0;
        long j = n.N;
        int i = n.O;
        String str = n.P;
        n.N = 0L;
        n.O = -1;
        n.P = null;
        Utilities.d.b(new mn3(n, j, z, z2, str, i));
        kq7.w1(this.currentAccount).e3(true);
        kq7.w1(this.currentAccount).u3();
        kq7.w1(this.currentAccount).K(false);
        byte[] bArr = tL_auth_authorization.future_auth_token;
        if (bArr != null) {
            boolean z3 = a41.a;
            mk4.b("saveLogInToken ".concat(new String(bArr, StandardCharsets.UTF_8)));
            ArrayList b = i70.b();
            if (b == null) {
                b = new ArrayList();
            }
            b.add(0, tL_auth_authorization);
            SharedPreferences sharedPreferences = a.b.getSharedPreferences("saved_tokens_login", 0);
            ArrayList arrayList2 = new ArrayList();
            sharedPreferences.edit().clear().apply();
            for (int i2 = 0; i2 < Math.min(20, b.size()); i2++) {
                arrayList2.add((TLRPC.TL_auth_authorization) b.get(i2));
            }
            if (arrayList2.size() > 0) {
                SharedPreferences.Editor edit = sharedPreferences.edit();
                edit.putInt("count", arrayList2.size());
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    SerializedData serializedData = new SerializedData(((TLRPC.TL_auth_authorization) arrayList2.get(i3)).getObjectSize());
                    ((TLRPC.TL_auth_authorization) arrayList2.get(i3)).serializeToStream(serializedData);
                    edit.putString("log_in_token_" + i3, Utilities.f(serializedData.toByteArray()));
                }
                edit.apply();
                BackupAgent.a();
            }
        } else {
            mk4.b("onAuthSuccess future_auth_token is empty");
        }
        if (z) {
            kq7 w1 = kq7.w1(this.currentAccount);
            w1.Z1.put(0, true);
            w1.a2.put(0, true);
        }
        q57.e0(this.currentAccount).f1("tg_placeholders_android", false, true);
        boolean z4 = tL_auth_authorization.setup_password_required;
        int i4 = tL_auth_authorization.otherwise_relogin_days;
        if (getParentActivity() != null) {
            an.p3(getParentActivity(), false);
        }
        D1();
        if (getParentActivity() instanceof LaunchActivity) {
            if (this.y) {
                this.y = false;
                this.u0 = true;
                ((LaunchActivity) getParentActivity()).Q0(this.currentAccount, new kd4((byte) 2, z));
                this.u0 = false;
                finishFragment();
                return;
            }
            if (z && z4) {
                ybe ybeVar = new ybe(6, null);
                ybeVar.M = i4;
                ybeVar.N = true;
                presentFragment(ybeVar, true);
            } else {
                Bundle m = sw2.m("afterSignup", z);
                lw6 lw6Var = new lw6();
                lw6Var.B0(m);
                presentFragment(lw6Var, true);
            }
            e38.f(this.currentAccount).k(e38.l0, new Object[0]);
            qo6.D0().V0(this.currentAccount, true);
            mv9.h0(true);
        } else if (getParentActivity() instanceof ExternalActionActivity) {
            ExternalActionActivity externalActionActivity = (ExternalActionActivity) getParentActivity();
            externalActionActivity.d(externalActionActivity.h, externalActionActivity.n, externalActionActivity.w, true, externalActionActivity.r, externalActionActivity.s ? 1 : 0);
            externalActionActivity.c.Z();
            ActionBarLayout actionBarLayout = externalActionActivity.d;
            if (actionBarLayout != null) {
                actionBarLayout.Z();
            }
            b6b b6bVar = externalActionActivity.e;
            if (b6bVar != null) {
                b6bVar.setVisibility(0);
            }
        }
    }

    public final void T1() {
        if (this.U[this.N ? 1 : 0]) {
            if (this.Z.getTag() != null) {
                if (getParentActivity() == null) {
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = qo6.M0(2131744285, "StopLoadingTitle");
                df dfVar = alertDialog$Builder.a;
                dfVar.V = M0;
                dfVar.X = qo6.M0(2131744286, "StopLoading");
                alertDialog$Builder.j(qo6.M0(2131742658, "WaitMore"), null);
                alertDialog$Builder.g(qo6.M0(2131744294, "Stop"), new or6(this, (byte) 0));
                showDialog(dfVar);
                return;
            }
            this.b[this.a].h(null);
        }
    }

    public final void V1() {
        int i = this.i0;
        if (i > 0) {
            i--;
            this.i0 = i;
        }
        if (i <= 0 && this.h0) {
            this.h0 = false;
            int i2 = this.a;
            if (i2 == 0) {
                h6b h6bVar = this.b[i2];
                if (h6bVar instanceof wu6) {
                    int i3 = wu6.n0;
                    ((wu6) h6bVar).s();
                }
            }
        }
    }

    public final void W1(String str, TLRPC.auth_SentCode auth_sentcode) {
        if (this.fragmentView == null) {
            this.w0 = new c56(this, str, auth_sentcode, (byte) 25);
            return;
        }
        this.e = true;
        Bundle bundle = new Bundle();
        bundle.putString("phone", "+" + str);
        bundle.putString("ephone", "+" + str);
        bundle.putString("phoneFormated", str);
        F1(bundle, auth_sentcode, true);
    }

    public final void Y1(Bundle bundle, TLRPC.auth_SentCode auth_sentcode, String str) {
        if (!this.x0) {
            return;
        }
        O1(false, true);
        this.x0 = false;
        ?? tLMethod = new TLMethod();
        tLMethod.phone_number = bundle.getString("phoneFormated");
        tLMethod.phone_code_hash = auth_sentcode.phone_code_hash;
        tLMethod.reason = str;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new l34(this, bundle, (byte) 20), 10);
    }

    public final void Z1(boolean z, boolean z2) {
        if (this.e0 == z && z2) {
            return;
        }
        this.e0 = z;
        if (an.E1()) {
            z = false;
        }
        if (z) {
            an.x1(this.fragmentView);
            an.b3(getParentActivity(), this.classGuid);
            if (z2) {
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
                this.d = duration;
                duration.setInterpolator(d93.f);
                this.d.addUpdateListener(new nr6(this, (byte) 0));
                this.d.addListener(new wr6(this, (byte) 0));
                this.d.start();
                return;
            }
            this.c.setVisibility(0);
            return;
        }
        an.D2(getParentActivity(), this.classGuid);
        if (z2) {
            ValueAnimator duration2 = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(300L);
            this.d = duration2;
            duration2.setInterpolator(tz3.e);
            this.d.addUpdateListener(new nr6(this, (byte) 1));
            this.d.addListener(new wr6(this, (byte) 1));
            this.d.start();
            return;
        }
        this.c.setVisibility(8);
    }

    public final void a2(int i, boolean z, Bundle bundle, boolean z2) {
        boolean z3;
        int i2;
        if (i != 0 && i != 5 && i != 6 && i != 9 && i != 10 && i != 12 && i != 17 && i != 16) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (i == this.a) {
            z = false;
        }
        int i3 = 8;
        if (z3) {
            if (i == 0) {
                this.w = true;
                this.x = true;
            }
            this.N = true;
            b2(false, z);
            c2(false, z, false);
            this.N = false;
            c2(false, z, false);
            if (!z) {
                b2(true, false);
            }
        } else {
            this.N = false;
            b2(false, z);
            c2(false, z, false);
            if (i != 8) {
                this.N = true;
            }
        }
        h6b[] h6bVarArr = this.b;
        if (z) {
            h6b h6bVar = h6bVarArr[this.a];
            h6b h6bVar2 = h6bVarArr[i];
            this.a = i;
            ImageView imageView = this.Y;
            if (h6bVar2.b() || this.y) {
                i3 = 0;
            }
            imageView.setVisibility(i3);
            h6bVar2.m(bundle, false);
            setParentActivityTitle(h6bVar2.getHeaderName());
            h6bVar2.j();
            Point point = an.q;
            int i4 = point.x;
            if (z2) {
                i4 = -i4;
            }
            h6bVar2.setX(i4);
            h6bVar2.setVisibility(0);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.addListener(new oy(this, z3, h6bVar, (byte) 6));
            Property property = View.TRANSLATION_X;
            int i5 = point.x;
            if (!z2) {
                i5 = -i5;
            }
            animatorSet.playTogether(ObjectAnimator.ofFloat(h6bVar, property, i5), ObjectAnimator.ofFloat(h6bVar2, property, 0.0f));
            animatorSet.setDuration(300L);
            animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
            animatorSet.start();
            Z1(h6bVar2.a(), true);
            return;
        }
        ImageView imageView2 = this.Y;
        if (!h6bVarArr[i].b() && !this.y) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        imageView2.setVisibility(i2);
        h6bVarArr[this.a].setVisibility(8);
        h6bVarArr[this.a].f();
        this.a = i;
        h6bVarArr[i].m(bundle, false);
        h6bVarArr[i].setVisibility(0);
        setParentActivityTitle(h6bVarArr[i].getHeaderName());
        h6bVarArr[i].j();
        Z1(h6bVarArr[i].a(), false);
    }

    public final void b2(boolean z, boolean z2) {
        TimeInterpolator timeInterpolator;
        boolean z3 = this.N;
        boolean z4 = !z3 ? 1 : 0;
        boolean[] zArr = this.U;
        if (zArr[z3 ? 1 : 0] != z) {
            AnimatorSet[] animatorSetArr = this.O;
            AnimatorSet animatorSet = animatorSetArr[z3 ? 1 : 0];
            if (animatorSet != null) {
                if (z2) {
                    animatorSet.removeAllListeners();
                }
                animatorSetArr[this.N ? 1 : 0].cancel();
            }
            boolean z5 = this.N;
            zArr[z5 ? 1 : 0] = z;
            if (z2) {
                animatorSetArr[z5 ? 1 : 0] = new AnimatorSet();
                if (!z3) {
                    this.R.e(z, z2);
                }
                animatorSetArr[this.N ? 1 : 0].addListener(new y5(this, z4, z, (byte) 4));
                int i = 150;
                if (!z3) {
                    if (z) {
                        timeInterpolator = an.F;
                        i = 200;
                    } else {
                        timeInterpolator = an.G;
                    }
                } else {
                    timeInterpolator = null;
                }
                animatorSetArr[this.N ? 1 : 0].setDuration(i);
                animatorSetArr[this.N ? 1 : 0].setInterpolator(timeInterpolator);
                animatorSetArr[this.N ? 1 : 0].start();
            } else if (!z3) {
                this.R.e(z, z2);
            }
        }
    }

    public final void c2(boolean z, boolean z2, boolean z3) {
        boolean[] zArr = this.o0;
        if (z2 && zArr[this.N ? 1 : 0] == z && !z3) {
            return;
        }
        if (Looper.myLooper() != Looper.getMainLooper()) {
            an.h3(new rr6(this, z, z2, z3));
            return;
        }
        boolean z4 = this.N;
        boolean[] zArr2 = this.q0;
        if (!z3 && z4) {
            zArr[z4 ? 1 : 0] = z;
            if (z2) {
                boolean z5 = zArr2[z4 ? 1 : 0];
                Runnable[] runnableArr = this.p0;
                if (z5) {
                    an.r(runnableArr[z4 ? 1 : 0]);
                    zArr2[this.N ? 1 : 0] = false;
                    return;
                } else if (z) {
                    rr6 rr6Var = new rr6(this, z4 ? 1 : 0, z, z2);
                    runnableArr[z4 ? 1 : 0] = rr6Var;
                    an.i3(rr6Var, 2000L);
                    zArr2[this.N ? 1 : 0] = true;
                    return;
                }
            }
        } else {
            zArr2[z4 ? 1 : 0] = false;
            zArr[z4 ? 1 : 0] = z;
        }
        AnimatorSet animatorSet = this.P;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        if (!z4) {
            this.R.b.a(z, z2);
            return;
        }
        float f = 0.0f;
        float f2 = 1.0f;
        if (z2) {
            this.P = new AnimatorSet();
            if (z) {
                f2 = 0.0f;
                f = 1.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            ofFloat.addListener(new pp4((byte) 11, this, z));
            ofFloat.addUpdateListener(new nr6(this, (byte) 2));
            this.P.playTogether(ofFloat);
            this.P.setDuration(150L);
            this.P.start();
            return;
        }
        RadialProgressView radialProgressView = this.Z;
        if (z) {
            radialProgressView.setVisibility(0);
            this.Z.setScaleX(1.0f);
            this.Z.setScaleY(1.0f);
            this.Z.setAlpha(1.0f);
            return;
        }
        radialProgressView.setTag(null);
        this.Z.setVisibility(4);
        this.Z.setScaleX(0.1f);
        this.Z.setScaleY(0.1f);
        this.Z.setAlpha(0.0f);
    }

    @Override
    public final void clearViews() {
        View view = this.fragmentView;
        if (view != null) {
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            if (viewGroup != null) {
                try {
                    onRemoveFromParent();
                    viewGroup.removeViewInLayout(this.fragmentView);
                } catch (Exception e) {
                    mk4.g(e, true);
                }
            }
            if (this.u0) {
                this.t0 = this.fragmentView;
            }
            this.fragmentView = null;
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null && !this.u0) {
            ViewGroup viewGroup2 = (ViewGroup) aVar.getParent();
            if (viewGroup2 != null) {
                try {
                    viewGroup2.removeViewInLayout(this.actionBar);
                } catch (Exception e2) {
                    mk4.g(e2, true);
                }
            }
            this.actionBar = null;
        }
        clearSheets();
        this.parentLayout = null;
    }

    @Override
    public final android.view.View createView(android.content.Context r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xu6.createView(android.content.Context):android.view.View");
    }

    public final boolean d2(View view) {
        if (!H1()) {
            return an.J3(view);
        }
        return true;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.V1) {
            h2(true, false);
        } else if (i == e38.u1 && this.n0) {
            kq7 messagesController = getMessagesController();
            if (!messagesController.A3.contains("SETUP_LOGIN_EMAIL") && !messagesController.A3.contains("SETUP_LOGIN_EMAIL_NOSKIP")) {
                finishFragment();
            }
        }
    }

    public final void e2(boolean z, boolean z2) {
        if (z == this.E0) {
            return;
        }
        mr6 mr6Var = this.F0;
        if (mr6Var != null) {
            an.r(mr6Var);
            this.F0 = null;
        }
        this.E0 = z;
        this.a0.clearAnimation();
        ImageView imageView = this.a0;
        float f = 0.0f;
        int i = 0;
        if (z2) {
            imageView.setVisibility(0);
            ViewPropertyAnimator animate = this.a0.animate();
            if (z) {
                f = 1.0f;
            }
            animate.alpha(f).withEndAction(new lfe((byte) 26, this, z)).start();
            return;
        }
        if (!z) {
            i = 8;
        }
        imageView.setVisibility(i);
        ImageView imageView2 = this.a0;
        if (z) {
            f = 1.0f;
        }
        imageView2.setAlpha(f);
    }

    public final void f2(String str, String str2, String str3) {
        if (this.Z.getTag() != null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = qo6.M0(2131745658, "ResetMyAccountWarningText");
        df dfVar = alertDialog$Builder.a;
        dfVar.X = M0;
        dfVar.V = qo6.M0(2131745660, "ResetMyAccountWarning");
        alertDialog$Builder.j(qo6.M0(2131745659, "ResetMyAccountWarningReset"), new mv((Object) this, (Object) str, (Object) str2, (Object) str3, (byte) 14));
        alertDialog$Builder.g(qo6.M0(2131752532, "Cancel"), null);
        showDialog(dfVar);
    }

    public final void g2() {
        boolean z;
        this.fragmentView.setBackgroundColor(ord.v0(null, ord.X5, false));
        ImageView imageView = this.Y;
        int i = ord.A6;
        int v0 = ord.v0(null, i, false);
        B1(imageView, v0, this.z0, PorterDuff.Mode.SRC_ATOP);
        this.z0 = v0;
        ImageView imageView2 = this.Y;
        int i2 = ord.c6;
        int v02 = ord.v0(null, i2, false);
        C1(imageView2, v02, this.A0);
        this.A0 = v02;
        int v03 = ord.v0(null, i, false);
        if (v03 != this.B0 || this.b0.getColorFilter() == null) {
            this.b0.setColorFilter(new PorterDuffColorFilter(v03, PorterDuff.Mode.SRC_IN));
            this.B0 = v03;
        }
        ImageView imageView3 = this.a0;
        int v04 = ord.v0(null, i2, false);
        C1(imageView3, v04, this.C0);
        this.C0 = v04;
        RadialProgressView radialProgressView = this.Z;
        int i3 = ord.J9;
        radialProgressView.setProgressColor(ord.v0(null, i3, false));
        this.R.updateColors();
        this.Q.setColor(ord.v0(null, ord.I9, false));
        this.Q.setBackgroundColor(ord.v0(null, i3, false));
        for (h6b h6bVar : this.b) {
            h6bVar.updateColors();
        }
        da3 da3Var = this.c;
        ba3 ba3Var = da3Var.a;
        int v05 = ord.v0(null, ord.A6, false);
        if (v05 != da3Var.s || ba3Var.getColorFilter() == null) {
            da3Var.s = v05;
            ba3Var.setColorFilter(v05, PorterDuff.Mode.SRC_ATOP);
        }
        int v06 = ord.v0(null, ord.c6, false);
        int p = gr2.p(v06, 30);
        if (v06 != da3Var.w) {
            z = true;
        } else {
            z = false;
        }
        da3Var.w = v06;
        int i4 = 0;
        while (true) {
            View[] viewArr = da3Var.c;
            if (i4 >= viewArr.length) {
                break;
            }
            View view = viewArr[i4];
            if (view != null) {
                if (view.getBackground() != null) {
                    if (z) {
                        ord.G1(view.getBackground(), v06, false);
                        ord.G1(view.getBackground(), p, true);
                    }
                } else {
                    da3.a(i4, view);
                }
                if (view instanceof ca3) {
                    ((ca3) view).updateColors();
                }
            }
            i4++;
        }
        mu6 mu6Var = this.f0;
        if (mu6Var != null) {
            int i5 = mu6.J;
            mu6Var.b();
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return c7h.a(new k30(this, (byte) 9), ord.A6, ord.x6, ord.B6, ord.c6, ord.J9, ord.I9, ord.e6, ord.f6, ord.C6, ord.k7, ord.s6, ord.c7, ord.k6, ord.Fi, ord.K9, ord.j7, ord.D6, ord.S6, ord.Q6, ord.R6, ord.b5, ord.k5, ord.d5);
    }

    public final void h2(boolean z, boolean z2) {
        boolean z3;
        boolean z4;
        boolean z5;
        if (this.b0 != null) {
            int connectionState = getConnectionsManager().getConnectionState();
            if (this.D0 != connectionState || z2) {
                this.D0 = connectionState;
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("mainconfig", 0);
                String string = sharedPreferences.getString("proxy_ip", "");
                if (sharedPreferences.getBoolean("proxy_enabled", false) && !TextUtils.isEmpty(string)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                int i = this.D0;
                if (i != 3 && i != 5) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                if (i != 1 && i != 2 && i != 4) {
                    z5 = false;
                } else {
                    z5 = true;
                }
                if (z3) {
                    this.b0.b(true, z4, z);
                    e2(true, z);
                } else if ((getMessagesController().q3 && !pxa.v1.isEmpty()) || z5) {
                    this.b0.b(true, z4, z);
                    if (this.E0) {
                        return;
                    }
                    mr6 mr6Var = this.F0;
                    if (mr6Var != null) {
                        an.r(mr6Var);
                    }
                    this.E0 = true;
                    mr6 mr6Var2 = new mr6(this, (byte) 1);
                    this.F0 = mr6Var2;
                    an.i3(mr6Var2, 5000L);
                } else {
                    e2(false, z);
                }
            }
        }
    }

    @Override
    public final boolean isLightStatusBar() {
        if (gr2.h(ord.v0(null, ord.X5, true)) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return !this.n0;
    }

    @Override
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        jt6 jt6Var = (jt6) this.b[5];
        if (jt6Var != null) {
            jt6Var.R.h(i, i2, intent);
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (!this.n0 || this.a != 12) {
            int i = this.a;
            h6b[] h6bVarArr = this.b;
            if (i == 0 || (this.J == 3 && i == 12)) {
                if (z) {
                    for (h6b h6bVar : h6bVarArr) {
                        if (h6bVar != null) {
                            h6bVar.e();
                        }
                    }
                    D1();
                }
                return true;
            } else if (i == 6) {
                if (z) {
                    h6bVarArr[i].c(true);
                    a2(0, true, null, true);
                    return false;
                }
            } else if (i != 7 && i != 8) {
                if ((i < 1 || i > 4) && i != 11 && i != 15) {
                    if (i == 5) {
                        if (z) {
                            ((jt6) h6bVarArr[i]).x.callOnClick();
                            return false;
                        }
                    } else if (i == 9) {
                        if (z) {
                            h6bVarArr[i].c(true);
                            a2(7, true, null, true);
                            return false;
                        }
                    } else if (i == 10) {
                        if (z) {
                            h6bVarArr[i].c(true);
                            a2(9, true, null, true);
                            return false;
                        }
                    } else if (i == 13) {
                        if (z) {
                            h6bVarArr[i].c(true);
                            a2(12, true, null, true);
                            return false;
                        }
                    } else if (z && h6bVarArr[i].c(true)) {
                        a2(0, true, null, true);
                        return false;
                    }
                } else if (z && h6bVarArr[i].c(false)) {
                    a2(0, true, null, true);
                    return false;
                }
            } else if (z) {
                h6bVarArr[i].c(true);
                a2(6, true, null, true);
            }
        }
        return false;
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        Z1(this.b[this.a].a(), false);
        mu6 mu6Var = this.f0;
        if (mu6Var != null) {
            int i = mu6.J;
            mu6Var.a();
        }
    }

    @Override
    public final AnimatorSet onCustomTransitionAnimation(boolean z, Runnable runnable) {
        return null;
    }

    @Override
    public final void onDialogDismiss(Dialog dialog) {
        if (dialog == this.h) {
            ArrayList arrayList = this.r;
            if (!arrayList.isEmpty() && getParentActivity() != null) {
                try {
                    getParentActivity().requestPermissions((String[]) arrayList.toArray(new String[0]), 6);
                    return;
                } catch (Exception unused) {
                    return;
                }
            }
        }
        if (dialog == this.n) {
            ArrayList arrayList2 = this.s;
            if (!arrayList2.isEmpty() && getParentActivity() != null) {
                an.i3(new mr6(this, (byte) 0), 200L);
                this.i0++;
                try {
                    getParentActivity().requestPermissions((String[]) arrayList2.toArray(new String[0]), 7);
                } catch (Exception unused2) {
                    V1();
                }
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, e38.V1);
        getNotificationCenter().b(this, e38.u1);
        if (this.J == 0) {
            kq7 messagesController = getMessagesController();
            messagesController.getConnectionsManager().sendRequest(new TLMethod<>(), new ok7(messagesController, (byte) 24), 10);
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        Runnable[] runnableArr;
        super.onFragmentDestroy();
        int i = 0;
        while (true) {
            h6b[] h6bVarArr = this.b;
            if (i >= h6bVarArr.length) {
                break;
            }
            h6b h6bVar = h6bVarArr[i];
            if (h6bVar != null) {
                h6bVar.e();
            }
            i++;
        }
        df dfVar = this.V;
        if (dfVar != null) {
            dfVar.dismiss();
            this.V = null;
        }
        for (Runnable runnable : this.p0) {
            if (runnable != null) {
                an.r(runnable);
            }
        }
        getNotificationCenter().n(this, e38.V1);
        getNotificationCenter().n(this, e38.u1);
    }

    @Override
    public final void onPause() {
        super.onPause();
        if (this.y) {
            ConnectionsManager.getInstance(this.currentAccount).setAppPaused(true, false);
        }
        an.D2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        boolean z;
        if (i == 7 && (strArr.length == 0 || iArr.length == 0)) {
            V1();
        } else if (strArr.length != 0 && iArr.length != 0) {
            if (iArr[0] == 0) {
                z = true;
            } else {
                z = false;
            }
            if (i == 241) {
                int i2 = this.a;
                if (i2 == 0) {
                    wu6 wu6Var = (wu6) this.b[i2];
                    int i3 = wu6.n0;
                    Activity parentActivity = wu6Var.m0.getParentActivity();
                    if (parentActivity != null) {
                        if (h4b.b(a.b)) {
                            wu6Var.R = true;
                            wu6Var.h(null);
                        } else if (!wu6Var.b0 && !parentActivity.shouldShowRequestPermissionRationale(h4b.c())) {
                            try {
                                parentActivity.startActivity(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + a.b.getPackageName())));
                            } catch (Exception e) {
                                mk4.g(e, true);
                            }
                        }
                    }
                }
            } else if (i == 6) {
                this.w = false;
                int i4 = this.a;
                if (i4 == 0) {
                    h6b h6bVar = this.b[i4];
                    ((wu6) h6bVar).R = true;
                    h6bVar.h(null);
                }
            } else if (i == 7) {
                this.x = false;
                int i5 = this.a;
                if (i5 == 0) {
                    ((wu6) this.b[i5]).p();
                }
                V1();
            } else if (i == 20) {
                if (z) {
                    ((jt6) this.b[5]).R.l();
                }
            } else if (i == 151 && z) {
                jt6 jt6Var = (jt6) this.b[5];
                jt6Var.post(new vr6(jt6Var, (byte) 0));
            }
        }
    }

    @Override
    public final void onResume() {
        h6b h6bVar;
        int i;
        h6b[] h6bVarArr = this.b;
        super.onResume();
        if (this.y) {
            ConnectionsManager.getInstance(this.currentAccount).setAppPaused(false, false);
        }
        an.a3(getParentActivity(), this.classGuid);
        View view = this.fragmentView;
        if (view != null) {
            view.requestLayout();
        }
        try {
            int i2 = this.a;
            if (i2 >= 1 && i2 <= 4) {
                h6b h6bVar2 = h6bVarArr[i2];
                if ((h6bVar2 instanceof cu6) && (i = ((cu6) h6bVar2).c0) != 0 && Math.abs((System.currentTimeMillis() / 1000) - i) >= 86400) {
                    h6bVarArr[this.a].c(true);
                    a2(0, false, null, true);
                }
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
        int i3 = this.a;
        if (i3 == 0 && !this.g0 && (h6bVar = h6bVarArr[i3]) != null) {
            h6bVar.j();
        }
        if (H1()) {
            an.x1(this.fragmentView);
            an.b3(getParentActivity(), this.classGuid);
        }
        int i4 = this.a;
        if (i4 >= 0 && i4 < h6bVarArr.length) {
            h6bVarArr[i4].i();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            if (this.fragmentView != null && this.Y != null && this.b0 != null && this.a0 != null && this.Z != null && this.R != null && this.Q != null && this.c != null) {
                for (h6b h6bVar : this.b) {
                    if (h6bVar == null) {
                        return;
                    }
                }
                g2();
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        try {
            Bundle bundle2 = new Bundle();
            bundle2.putInt("currentViewNum", this.a);
            bundle2.putInt("syncContacts", this.H ? 1 : 0);
            for (int i = 0; i <= this.a; i++) {
                h6b h6bVar = this.b[i];
                if (h6bVar != null) {
                    h6bVar.l(bundle2);
                }
            }
            Context context = a.b;
            StringBuilder sb = new StringBuilder();
            sb.append("logininfo2");
            if (this.y) {
                str = "_" + this.currentAccount;
            } else {
                str = "";
            }
            sb.append(str);
            SharedPreferences.Editor edit = context.getSharedPreferences(sb.toString(), 0).edit();
            edit.clear();
            X1(bundle2, edit, null);
            edit.commit();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    public xu6() {
        super(null);
        this.b = new h6b[19];
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.w = true;
        this.x = true;
        this.H = true;
        this.I = false;
        this.J = (byte) 0;
        this.O = new AnimatorSet[2];
        this.U = new boolean[]{true, false};
        this.e0 = false;
        this.o0 = new boolean[2];
        this.p0 = new Runnable[2];
        this.q0 = new boolean[2];
    }
}
