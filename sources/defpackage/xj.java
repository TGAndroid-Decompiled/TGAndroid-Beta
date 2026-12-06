package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.net.Uri;
import android.text.Html;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.URLSpan;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import j$.time.Instant;
import j$.time.LocalDate;
import j$.time.ZoneId;
import j$.time.temporal.ChronoUnit;
import java.io.File;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadioButton;
import org.telegram.ui.Components.ThemeEditorView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
public abstract class xj {
    public static final Pattern a = Pattern.compile("^([a-zA-Z][a-zA-Z0-9+\\-.]*://)?([a-zA-Z0-9\\-]+\\.)+[a-zA-Z]{2,}(:\\d+)?(/[^\\s]*)?$");

    public static wd A(Activity activity) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        SpannableStringBuilder U2 = ul.U2(fg6.M0(2131746979, null));
        wd wdVar = alertDialog$Builder.a;
        wdVar.U = U2;
        int i = svb.L5;
        alertDialog$Builder.l(2131624123, 72, svb.x0(null, i, false), null);
        alertDialog$Builder.m(i, null);
        alertDialog$Builder.j(fg6.M0(2131746975, null), new cf(activity, (byte) 0));
        alertDialog$Builder.g(fg6.M0(2131751730, null), null);
        return wdVar;
    }

    public static wd B(Activity activity, boolean z, TLRPC.User user, zj7 zj7Var, nvb nvbVar) {
        int i;
        int i2;
        int x0;
        boolean z2;
        int[] iArr = new int[1];
        String[] strArr = {fg6.M0(2131745290, null), fg6.M0(2131745289, null), fg6.M0(2131745288, null), fg6.M0(2131745287, null)};
        LinearLayout l = gu2.l(activity, 1);
        l.setPadding(0, 0, 0, ul.M(4.0f));
        TextView textView = new TextView(activity);
        if (z) {
            textView.setText(fg6.M0(2131748588, null));
        } else if (user != null) {
            textView.setText(fg6.a0(null, null, 2131748585, ijc.k(user, true)));
        } else {
            textView.setText(fg6.M0(2131748586, null));
        }
        qwb.X(textView, svb.j5, nvbVar);
        textView.setTextSize(1, 16.0f);
        int i3 = 3;
        if (fg6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 48);
        if (fg6.a0) {
            i3 = 5;
        }
        int i4 = i3 | 48;
        if (z) {
            i2 = 4;
        } else {
            i2 = 0;
        }
        l.addView(textView, n0f.t(-2, -2, i4, 24, i2, 24, 8));
        for (int i5 = 0; i5 < 4; i5++) {
            l99 l99Var = new l99(activity, nvbVar);
            l99Var.d = (byte) 42;
            l99Var.setPadding(ul.M(4.0f), 0, ul.M(4.0f), 0);
            l99Var.setTag(Integer.valueOf(i5));
            a(l99Var, svb.g7, svb.E5, nvbVar);
            String str = strArr[i5];
            if (iArr[0] == i5) {
                z2 = true;
            } else {
                z2 = false;
            }
            l99Var.b(str, z2);
            l.addView(l99Var);
            l99Var.setOnClickListener(new bg(iArr, l));
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nvbVar, activity);
        wd wdVar = alertDialog$Builder.a;
        if (z) {
            wdVar.S = fg6.M0(2131748587, null);
        } else {
            int i6 = svb.L5;
            if (nvbVar != null) {
                x0 = nvbVar.g(i6);
            } else {
                x0 = svb.x0(null, i6, false);
            }
            wdVar.c0 = new ula(activity, 0);
            wdVar.d0 = x0;
            wdVar.e0 = -1;
            if (nvbVar == null) {
                alertDialog$Builder.m(i6, null);
            }
        }
        alertDialog$Builder.n(l);
        alertDialog$Builder.j(fg6.M0(2131745132, null), new o(iArr, zj7Var, (byte) 7));
        alertDialog$Builder.h(fg6.M0(2131752563, null), null);
        return wdVar;
    }

    public static qy0 C(final long j, final long j2, final nvb nvbVar, final e eVar) {
        if (eVar.getParentActivity() == null) {
            return null;
        }
        qy0 i = er8.i(eVar.getParentActivity(), false, 1, nvbVar);
        i.O = fg6.M0(2131747599, null);
        i.P = true;
        CharSequence[] charSequenceArr = {fg6.a0("MuteFor", null, 2131748056, fg6.G(1, "Hours", new Object[0])), fg6.a0("MuteFor", null, 2131748056, fg6.G(8, "Hours", new Object[0])), fg6.a0("MuteFor", null, 2131748056, fg6.G(2, "Days", new Object[0])), fg6.M0(2131748057, null)};
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() {
            @Override
            public final void onClick(DialogInterface dialogInterface, int i2) {
                int i3;
                if (i2 == 0) {
                    i3 = 0;
                } else {
                    int i4 = 1;
                    if (i2 != 1) {
                        i4 = 2;
                        if (i2 != 2) {
                            i4 = 3;
                        }
                    }
                    i3 = i4;
                }
                xv7.n(uic.t0).T(j, i3, j2);
                e eVar2 = eVar;
                if (h41.a(eVar2)) {
                    h41.z(eVar2, i3, 0, nvbVar).j();
                }
            }
        };
        i.L = charSequenceArr;
        i.K = onClickListener;
        return i;
    }

    public static void D(Context context, nvb nvbVar, vj vjVar) {
        int x0;
        int x02;
        int x03;
        int x04;
        int x05;
        if (context == null) {
            return;
        }
        int i = svb.j5;
        if (nvbVar != null) {
            x0 = nvbVar.g(i);
            x02 = nvbVar.g(svb.h5);
            nvbVar.g(svb.yj);
            nvbVar.g(svb.Cj);
            nvbVar.g(svb.E8);
            nvbVar.g(svb.G8);
            nvbVar.g(svb.i6);
            x03 = nvbVar.g(svb.Hi);
            x04 = nvbVar.g(svb.Di);
            x05 = nvbVar.g(svb.Fi);
        } else {
            x0 = svb.x0(null, i, false);
            x02 = svb.x0(null, svb.h5, false);
            svb.x0(null, svb.yj, false);
            svb.x0(null, svb.Cj, false);
            svb.x0(null, svb.E8, false);
            svb.x0(null, svb.G8, false);
            svb.x0(null, svb.i6, false);
            x03 = svb.x0(null, svb.Hi, false);
            x04 = svb.x0(null, svb.Di, false);
            x05 = svb.x0(null, svb.Fi, false);
        }
        int i2 = x04;
        int i3 = x05;
        in6 in6Var = new in6(context, nvbVar);
        ((qy0) in6Var.a).u0 = false;
        int[] iArr = {30, 60, 120, 180, 480, 1440, 2880, 4320, 5760, 7200, 8640, 10080, 20160, 30240, 44640, 89280, 133920, 178560, 223200, 267840, 525600};
        kj kjVar = new kj(context, nvbVar, iArr);
        kjVar.setMinValue(0);
        kjVar.setMaxValue(20);
        kjVar.setTextColor(x0);
        kjVar.setValue(0);
        kjVar.setFormatter(new dh(iArr, (byte) 1));
        fj fjVar = new fj(context, kjVar, (byte) 1);
        fjVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        fjVar.addView(frameLayout, n0f.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(fg6.M0(2131748054, null));
        textView.setTextColor(x0);
        gu2.s(textView, 1, 20.0f);
        frameLayout.addView(textView, n0f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new r8((byte) 13));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        fjVar.addView(linearLayout, n0f.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        zb zbVar = new zb(context, (byte) 6);
        linearLayout.addView(kjVar, n0f.l(1.0f, 0, 270));
        kjVar.setOnValueChangedListener(new pg((byte) 18));
        zbVar.setPadding(ul.M(34.0f), 0, ul.M(34.0f), 0);
        zbVar.setGravity(17);
        zbVar.setTextColor(x03);
        zbVar.setTextSize(1, 14.0f);
        zbVar.setTypeface(ul.o());
        int M = ul.M(8.0f);
        zbVar.setBackgroundDrawable(svb.i0(M, M, M, M, i2, i3, i3));
        zbVar.setText(fg6.M0(2131753851, null));
        fjVar.addView(zbVar, n0f.t(-1, 48, 83, 16, 15, 16, 16));
        zbVar.setOnClickListener(new qg(iArr, kjVar, vjVar, in6Var, (byte) 2));
        qy0 qy0Var = (qy0) in6Var.a;
        qy0Var.N = fjVar;
        qy0Var.show();
        qy0Var.o0(x02);
        qy0Var.G(x02);
    }

    public static AlertDialog$Builder E(Context context, String str, String str2) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
        wd wdVar = alertDialog$Builder.a;
        wdVar.S = str;
        HashMap hashMap = new HashMap();
        int i = svb.L5;
        hashMap.put("info1", Integer.valueOf(svb.x0(null, i, false)));
        hashMap.put("info2", Integer.valueOf(svb.x0(null, i, false)));
        alertDialog$Builder.l(2131624111, 52, svb.x0(null, i, false), hashMap);
        alertDialog$Builder.m(i, null);
        wdVar.X = true;
        alertDialog$Builder.j(fg6.M0(2131751999, null), null);
        wdVar.U = str2;
        return alertDialog$Builder;
    }

    public static wd F(Activity activity, long j, final long j2, int i, final Runnable runnable, nvb nvbVar) {
        int i2;
        int i3;
        char c;
        CharSequence[] charSequenceArr;
        boolean z;
        final long j3 = j;
        final int i4 = i;
        final SharedPreferences sharedPreferences = qh7.s1(uic.t0).Z3;
        final int[] iArr = new int[1];
        if (j3 != 0) {
            i3 = 0;
            int i5 = sharedPreferences.getInt("priority_" + j3, 3);
            iArr[0] = i5;
            if (i5 == 3) {
                iArr[0] = 0;
            } else if (i5 == 4) {
                iArr[0] = 1;
            } else if (i5 == 5) {
                iArr[0] = 2;
            } else if (i5 == 0) {
                iArr[0] = 3;
            } else {
                iArr[0] = 4;
            }
            charSequenceArr = new String[]{fg6.M0(2131747555, null), fg6.M0(2131747557, null), fg6.M0(2131747556, null), fg6.M0(2131747558, null), fg6.M0(2131747554, null)};
            i2 = 1;
        } else {
            i2 = 1;
            i3 = 0;
            if (i4 == 1) {
                iArr[0] = sharedPreferences.getInt("priority_messages", 1);
            } else if (i4 == 0) {
                iArr[0] = sharedPreferences.getInt("priority_group", 1);
            } else if (i4 == 2) {
                iArr[0] = sharedPreferences.getInt("priority_channel", 1);
            } else if (i4 == 3) {
                iArr[0] = sharedPreferences.getInt("priority_stories", 1);
            } else if (i4 == 4 || i4 == 5) {
                iArr[0] = sharedPreferences.getInt("priority_react", 1);
            }
            int i6 = iArr[0];
            if (i6 == 4) {
                iArr[0] = 0;
            } else if (i6 == 5) {
                iArr[0] = 1;
            } else {
                c = 2;
                if (i6 == 0) {
                    iArr[0] = 2;
                } else {
                    iArr[0] = 3;
                }
                CharSequence[] charSequenceArr2 = new String[4];
                charSequenceArr2[0] = fg6.M0(2131747557, null);
                charSequenceArr2[1] = fg6.M0(2131747556, null);
                charSequenceArr2[c] = fg6.M0(2131747558, null);
                charSequenceArr2[3] = fg6.M0(2131747554, null);
                charSequenceArr = charSequenceArr2;
            }
            c = 2;
            CharSequence[] charSequenceArr22 = new String[4];
            charSequenceArr22[0] = fg6.M0(2131747557, null);
            charSequenceArr22[1] = fg6.M0(2131747556, null);
            charSequenceArr22[c] = fg6.M0(2131747558, null);
            charSequenceArr22[3] = fg6.M0(2131747554, null);
            charSequenceArr = charSequenceArr22;
        }
        LinearLayout l = gu2.l(activity, i2);
        int i7 = i3;
        final AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(i7, nvbVar, activity);
        int i8 = i7;
        while (i8 < charSequenceArr.length) {
            l99 l99Var = new l99(activity, nvbVar);
            l99Var.setPadding(ul.M(4.0f), i7, ul.M(4.0f), i7);
            l99Var.setTag(Integer.valueOf(i8));
            a(l99Var, svb.g7, svb.E5, nvbVar);
            CharSequence charSequence = charSequenceArr[i8];
            if (iArr[i7] == i8) {
                z = 1;
            } else {
                z = i7;
            }
            l99Var.b(charSequence, z);
            l.addView(l99Var);
            l99Var.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    int i9;
                    int intValue = ((Integer) view.getTag()).intValue();
                    int[] iArr2 = iArr;
                    int i10 = 0;
                    iArr2[0] = intValue;
                    SharedPreferences.Editor edit = qh7.s1(uic.t0).Z3.edit();
                    long j4 = j3;
                    if (j4 != 0) {
                        int i11 = iArr2[0];
                        if (i11 == 0) {
                            i10 = 3;
                        } else if (i11 == 1) {
                            i10 = 4;
                        } else if (i11 == 2) {
                            i10 = 5;
                        } else if (i11 != 3) {
                            i10 = 1;
                        }
                        edit.putInt("priority_" + j4, i10);
                        xv7.n(uic.t0).f(j4, j2);
                    } else {
                        int i12 = iArr2[0];
                        if (i12 == 0) {
                            i9 = 4;
                        } else if (i12 == 1) {
                            i9 = 5;
                        } else if (i12 == 2) {
                            i9 = 0;
                        } else {
                            i9 = 1;
                        }
                        int i13 = i4;
                        SharedPreferences sharedPreferences2 = sharedPreferences;
                        if (i13 == 1) {
                            edit.putInt("priority_messages", i9);
                            iArr2[0] = sharedPreferences2.getInt("priority_messages", 1);
                        } else if (i13 == 0) {
                            edit.putInt("priority_group", i9);
                            iArr2[0] = sharedPreferences2.getInt("priority_group", 1);
                        } else if (i13 == 2) {
                            edit.putInt("priority_channel", i9);
                            iArr2[0] = sharedPreferences2.getInt("priority_channel", 1);
                        } else if (i13 == 3) {
                            edit.putInt("priority_stories", i9);
                            iArr2[0] = sharedPreferences2.getInt("priority_stories", 1);
                        } else if (i13 == 4 || i13 == 5) {
                            edit.putInt("priority_react", i9);
                            iArr2[0] = sharedPreferences2.getInt("priority_react", 1);
                        }
                        xv7.n(uic.t0).g(i13);
                    }
                    edit.commit();
                    alertDialog$Builder.a.J0.run();
                    runnable.run();
                }
            });
            i8++;
            j3 = j;
            i4 = i;
            i7 = i7;
        }
        String M0 = fg6.M0(2131747581, null);
        wd wdVar = alertDialog$Builder.a;
        wdVar.S = M0;
        alertDialog$Builder.n(l);
        alertDialog$Builder.j(fg6.M0(2131752563, null), null);
        return wdVar;
    }

    public static void G(int i, long j, b83 b83Var, Context context, TLRPC.Photo photo) {
        if (context != null) {
            bh bhVar = new bh(i, j, b83Var, context, photo);
            qy0 qy0Var = new qy0(1, (nvb) b83Var, context, true);
            qy0Var.F();
            qy0Var.O = fg6.M0(2131745885, null);
            qy0Var.P = true;
            ch chVar = new ch(new int[]{0, 6, 1, 2, 3, 4, 5, 100}, context, b83Var, bhVar, (byte) 0);
            qy0Var.L = new CharSequence[]{fg6.M0(2131745894, null), fg6.M0(2131745900, null), fg6.M0(2131745893, null), fg6.M0(2131745902, null), fg6.M0(2131745899, null), fg6.M0(2131745897, null), fg6.M0(2131745896, null), fg6.M0(2131745898, null)};
            qy0Var.M = new int[]{2131232103, 2131232343, 2131232346, 2131232076, 2131232342, 2131232345, 2131232347, 2131232344};
            qy0Var.K = chVar;
            qy0Var.show();
        }
    }

    public static in6 H(final Context context, final long j, long j2, int i, boolean z, final vj vjVar, Runnable runnable, uj ujVar, nvb nvbVar) {
        int i2;
        ViewGroup viewGroup;
        Context context2;
        FrameLayout frameLayout;
        FrameLayout frameLayout2;
        boolean[] zArr;
        ww7 ww7Var;
        long j3;
        int i3;
        t7 t7Var;
        boolean[] zArr2;
        int[] iArr;
        String[] strArr;
        TextView textView;
        Calendar calendar;
        boolean[] zArr3;
        int i4;
        int i5;
        ViewGroup viewGroup2;
        String[] strArr2;
        int[] iArr2;
        t7 t7Var2;
        TextView textView2;
        TextView textView3;
        ie7 ie7Var;
        qy0 qy0Var;
        final t7 t7Var3;
        int i6;
        View view;
        TLRPC.User X1;
        TLRPC.UserStatus userStatus;
        int i7;
        if (context == null) {
            return null;
        }
        final int[] iArr3 = {i};
        long e = uic.h(uic.t0).e();
        final in6 in6Var = new in6(context, nvbVar);
        ((qy0) in6Var.a).u0 = false;
        ww7 ww7Var2 = new ww7(context, nvbVar);
        int i8 = ujVar.a;
        int i9 = ujVar.c;
        int i10 = ujVar.b;
        ww7Var2.setTextColor(i8);
        ww7Var2.setTextOffset(ul.M(10.0f));
        ww7Var2.setItemCount(5);
        final ?? ww7Var3 = new ww7(context, nvbVar);
        ww7Var3.setWrapSelectorWheel(true);
        ww7Var3.setAllItemsCount(24);
        ww7Var3.setItemCount(5);
        ww7Var3.setTextColor(i8);
        ww7Var3.setTextOffset(-ul.M(10.0f));
        final ?? ww7Var4 = new ww7(context, nvbVar);
        ww7Var4.setWrapSelectorWheel(true);
        ww7Var4.setAllItemsCount(60);
        ww7Var4.setItemCount(5);
        ww7Var4.setTextColor(i8);
        ww7Var4.setTextOffset(-ul.M(34.0f));
        ?? frameLayout3 = new FrameLayout(context);
        ?? oiVar = new oi(context, ww7Var2, ww7Var3, ww7Var4, (byte) 1);
        oiVar.setClipToPadding(false);
        oiVar.setClipChildren(false);
        oiVar.setOrientation(1);
        frameLayout3.addView(oiVar, n0f.c(-1.0f, -1));
        FrameLayout frameLayout4 = new FrameLayout(context);
        frameLayout3.addView(frameLayout4, n0f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 120.0f));
        FrameLayout frameLayout5 = new FrameLayout(context);
        oiVar.addView(frameLayout5, n0f.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView4 = new TextView(context);
        if (j == e) {
            i2 = 0;
            textView4.setText(fg6.M0(2131745187, null));
        } else {
            i2 = 0;
            textView4.setText(fg6.M0(2131745532, null));
        }
        textView4.setTextColor(i8);
        textView4.setTextSize(1, 20.0f);
        textView4.setTypeface(ul.o());
        frameLayout5.addView(textView4, n0f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView4.setOnTouchListener(new r8((byte) 12));
        boolean[] zArr4 = new boolean[1];
        zArr4[i2] = true;
        if (!ai3.D(j) || j == e || (X1 = qh7.s1(uic.t0).X1(Long.valueOf(j))) == null || X1.bot || (userStatus = X1.status) == null || userStatus.expires <= 0) {
            viewGroup = oiVar;
            context2 = context;
            frameLayout = frameLayout5;
            frameLayout2 = frameLayout4;
            zArr = zArr4;
            ww7Var = ww7Var2;
            j3 = e;
            i3 = -1;
            t7Var = null;
        } else {
            String k = ijc.k(X1, true);
            if (k.length() > 10) {
                i7 = i2;
                k = k.substring(i7, 10).concat("…");
            } else {
                i7 = i2;
            }
            String str = k;
            frameLayout2 = frameLayout4;
            zArr = zArr4;
            viewGroup = oiVar;
            ww7Var = ww7Var2;
            j3 = e;
            i3 = -1;
            t7 t7Var4 = new t7(context, null, 0, ujVar.a, false, nvbVar);
            context2 = context;
            t7Var4.setLongClickEnabled(i7);
            t7Var4.setSubMenuOpenSide(2);
            t7Var4.setIcon(2131231250);
            t7Var4.setBackground(svb.f0(i9, 1, -1));
            frameLayout = frameLayout5;
            frameLayout.addView(t7Var4, n0f.d(40, 40.0f, 53, 0.0f, 8.0f, 5.0f, 0.0f));
            t7Var4.g(1, fg6.a0(null, null, 2131745523, str));
            t7Var4.setContentDescription(fg6.M0(2131754834, null));
            t7Var = t7Var4;
        }
        if (t7Var != null) {
            t7Var.setOnClickListener(new t(t7Var, ujVar, (byte) 13));
            zArr2 = zArr;
            t7Var.setDelegate(new we(vjVar, zArr2, in6Var, (byte) 0));
        } else {
            zArr2 = zArr;
        }
        ?? imageView = new ImageView(context2);
        final d99 d99Var = new d99(2131624112, ul.M(24.0f), ul.M(24.0f), true, null);
        d99Var.F(true);
        d99Var.h = true;
        d99Var.start();
        d99Var.I(40);
        d99Var.L(40);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setAnimation(d99Var);
        imageView.setColorFilter(new PorterDuffColorFilter(i8, PorterDuff.Mode.SRC_IN));
        imageView.setBackground(svb.f0(i9, 1, i3));
        frameLayout.addView(imageView, n0f.d(40, 40.0f, 53, 0.0f, 8.0f, (t7Var != null ? 42 : 0) + 8, 0.0f));
        ?? linearLayout = new LinearLayout(context2);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        ViewGroup viewGroup3 = viewGroup;
        viewGroup3.addView((View) linearLayout, n0f.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        Calendar calendar2 = Calendar.getInstance();
        final zb zbVar = new zb(context2, (byte) 1);
        linearLayout.addView(ww7Var, n0f.l(0.5f, 0, 270));
        ww7Var.setMinValue(0);
        ww7Var.setMaxValue(365);
        ww7Var.setWrapSelectorWheel(false);
        ww7Var.setFormatter(new e((byte) 18));
        final ww7 ww7Var5 = ww7Var;
        final long j4 = j3;
        uw7 uw7Var = new uw7() {
            @Override
            public final void h(ww7 ww7Var6, int i11) {
                int i12;
                if (j4 == j) {
                    i12 = 1;
                } else {
                    i12 = 0;
                }
                xj.g(zb.this, null, 0L, 0L, i12, ww7Var5, ww7Var3, ww7Var4);
            }
        };
        ww7Var5.setOnValueChangedListener(uw7Var);
        ww7Var3.setMinValue(0);
        ww7Var3.setMaxValue(23);
        linearLayout.addView(ww7Var3, n0f.l(0.2f, 0, 270));
        ww7Var3.setFormatter(new e((byte) 20));
        ww7Var3.setOnValueChangedListener(uw7Var);
        ww7Var4.setMinValue(0);
        ww7Var4.setMaxValue(59);
        ww7Var4.setValue(0);
        ww7Var4.setFormatter(new e((byte) 21));
        linearLayout.addView(ww7Var4, n0f.l(0.3f, 0, 270));
        ww7Var4.setOnValueChangedListener(uw7Var);
        if (j2 > 0 && j2 != 2147483646) {
            long j5 = 1000 * j2;
            calendar2.setTimeInMillis(System.currentTimeMillis());
            calendar2.set(12, 0);
            calendar2.set(13, 0);
            calendar2.set(14, 0);
            calendar2.set(11, 0);
            int timeInMillis = (int) ((j5 - calendar2.getTimeInMillis()) / 86400000);
            calendar2.setTimeInMillis(j5);
            if (timeInMillis >= 0) {
                ww7Var4.setValue(calendar2.get(12));
                ww7Var3.setValue(calendar2.get(11));
                ww7Var5 = ww7Var5;
                ww7Var5.setValue(timeInMillis);
            } else {
                ww7Var5 = ww7Var5;
            }
        }
        final boolean[] zArr5 = {true};
        g(zbVar, null, 0L, 0L, j4 == j ? 1 : 0, ww7Var5, ww7Var3, ww7Var4);
        if (ConnectionsManager.getInstance(uic.t0).isTestBackend()) {
            iArr = new int[]{0, 60, 300, 86400, 604800, 1209600, 2592000, 7862400, 15724800, 31536000};
            strArr = new String[]{fg6.M0(2131748244, null), "Every minute", "Every 5 minutes", fg6.M0(2131748246, null), fg6.M0(2131748243, null), fg6.M0(2131748247, null), fg6.M0(2131748245, null), fg6.M0(2131748249, null), fg6.M0(2131748248, null), fg6.M0(2131748242, null)};
            textView = null;
        } else {
            iArr = new int[]{0, 86400, 604800, 1209600, 2592000, 7862400, 15724800, 31536000};
            textView = null;
            strArr = new String[]{fg6.M0(2131748244, null), fg6.M0(2131748246, null), fg6.M0(2131748243, null), fg6.M0(2131748247, null), fg6.M0(2131748245, null), fg6.M0(2131748249, null), fg6.M0(2131748248, null), fg6.M0(2131748242, null)};
        }
        if (z) {
            calendar = calendar2;
            zArr3 = zArr2;
            i4 = i10;
            i5 = 0;
            viewGroup2 = viewGroup3;
            strArr2 = strArr;
            iArr2 = iArr;
            t7Var2 = t7Var;
            textView2 = textView;
            textView3 = textView2;
            ie7Var = textView3;
        } else {
            ?? frameLayout6 = new FrameLayout(context2);
            int v = svb.v(i10, svb.r1(0.075f, i8));
            String[] strArr3 = strArr;
            int r1 = svb.r1(0.1f, i8);
            zArr3 = zArr2;
            textView3 = new TextView(context2);
            int[] iArr4 = iArr;
            calendar = calendar2;
            textView3.setTextSize(1, 13.0f);
            textView3.setTextColor(i8);
            i5 = 0;
            textView3.setPadding(ul.M(12.0f), 0, ul.M(12.0f), 0);
            int M = ul.M(14.0f);
            int v2 = svb.v(v, r1);
            textView3.setBackground(svb.i0(M, M, M, M, v, v2, v2));
            textView3.setGravity(17);
            i4 = i10;
            strArr2 = strArr3;
            ie7 ie7Var2 = new ie7(iArr4, iArr3, strArr2, textView3, (byte) 6);
            iArr2 = iArr4;
            ie7Var2.run();
            frameLayout6.addView(textView3, n0f.d(-2, 28.0f, 1, 32.0f, 4.0f, 32.0f, 5.0f));
            ViewGroup viewGroup4 = viewGroup3;
            viewGroup4.addView((View) frameLayout6, n0f.o(-1, -2));
            t7Var2 = t7Var;
            ie7Var = ie7Var2;
            textView2 = frameLayout6;
            viewGroup2 = viewGroup4;
        }
        zbVar.setPadding(ul.M(34.0f), i5, ul.M(34.0f), i5);
        zbVar.setGravity(17);
        zbVar.setTextColor(ujVar.g);
        zbVar.setTextSize(1, 14.0f);
        zbVar.setTypeface(ul.o());
        int i11 = ujVar.h;
        float[] fArr = new float[1];
        fArr[i5] = 24.0f;
        zbVar.setBackground(jvb.e(i11, fArr));
        viewGroup2.addView(zbVar, n0f.t(-1, 48, 83, 16, 15, 16, 16));
        int i12 = i4;
        final Calendar calendar3 = calendar;
        final boolean[] zArr6 = zArr3;
        zbVar.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                int i13;
                zArr5[0] = false;
                if (j4 == j) {
                    i13 = 1;
                } else {
                    i13 = 0;
                }
                ww7 ww7Var6 = ww7Var5;
                ri riVar = ww7Var3;
                si siVar = ww7Var4;
                boolean g = xj.g(null, null, 0L, 0L, i13, ww7Var6, riVar, siVar);
                long currentTimeMillis = System.currentTimeMillis();
                Calendar calendar4 = calendar3;
                calendar4.setTimeInMillis(currentTimeMillis);
                calendar4.add(6, ww7Var6.getValue());
                calendar4.set(11, riVar.getValue());
                calendar4.set(12, siVar.getValue());
                if (g) {
                    calendar4.set(13, 0);
                    calendar4.set(14, 0);
                }
                boolean z2 = zArr6[0];
                vjVar.B((int) (calendar4.getTimeInMillis() / 1000), iArr3[0], z2);
                ((qy0) in6Var.a).w0.run();
            }
        });
        qy0 qy0Var2 = (qy0) in6Var.a;
        qy0Var2.N = frameLayout3;
        qy0Var2.show();
        qy0Var2.setOnDismissListener(new kg(runnable, zArr5));
        qy0Var2.o0(i12);
        qy0Var2.G(i12);
        if (textView3 != null) {
            String[] strArr4 = strArr2;
            t7Var3 = t7Var2;
            i6 = 1;
            view = imageView;
            qy0Var = qy0Var2;
            textView3.setOnClickListener(new mh(frameLayout2, nvbVar, qy0Var, (FrameLayout) textView2, iArr2, strArr4, iArr3, (ie7) ie7Var));
        } else {
            qy0Var = qy0Var2;
            t7Var3 = t7Var2;
            i6 = 1;
            view = imageView;
        }
        final uk5[] uk5VarArr = new uk5[i6];
        final qy0 qy0Var3 = qy0Var;
        final boolean[] zArr7 = zArr3;
        view.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                int i13;
                String M0;
                int i14;
                int i15;
                int i16;
                int i17;
                boolean[] zArr8 = zArr7;
                boolean z2 = zArr8[0];
                zArr8[0] = !z2;
                d99 d99Var2 = d99Var;
                int i18 = d99Var2.b0;
                if (!z2) {
                    if (i18 >= 40) {
                        d99Var2.I(0);
                    }
                    d99Var2.L(40);
                    d99Var2.start();
                } else {
                    if (i18 < 40) {
                        d99Var2.I(40);
                    }
                    d99Var2.L(80);
                    d99Var2.start();
                }
                uk5[] uk5VarArr2 = uk5VarArr;
                uk5 uk5Var = uk5VarArr2[0];
                if (uk5Var != null) {
                    uk5Var.f(true);
                    uk5VarArr2[0] = null;
                }
                qh7 s1 = qh7.s1(uic.t0);
                long j6 = j;
                TLRPC.User X12 = s1.X1(Long.valueOf(j6));
                TLRPC.Chat M02 = qh7.s1(uic.t0).M0(Long.valueOf(-j6));
                uk5 uk5Var2 = new uk5(context, 3);
                uk5VarArr2[0] = uk5Var2;
                uk5Var2.s();
                uk5Var2.setPadding(ul.M(8.0f), 0, ul.M(8.0f), 0);
                uk5Var2.r(20.0f);
                uk5Var2.t(ul.M(12.0f), ul.M(4.0f), svb.r1(0.25f, -16777216));
                if (se2.V(M02)) {
                    if (zArr8[0]) {
                        i17 = 2131745527;
                    } else {
                        i17 = 2131745531;
                    }
                    M0 = fg6.M0(i17, null);
                } else if (M02 == null && X12 != null) {
                    if (j6 == j4) {
                        if (zArr8[0]) {
                            i15 = 2131745524;
                        } else {
                            i15 = 2131745528;
                        }
                        M0 = fg6.M0(i15, null);
                    } else {
                        if (zArr8[0]) {
                            i14 = 2131745526;
                        } else {
                            i14 = 2131745530;
                        }
                        M0 = fg6.a0(null, null, i14, ijc.l(X12));
                    }
                } else {
                    if (zArr8[0]) {
                        i13 = 2131745525;
                    } else {
                        i13 = 2131745529;
                    }
                    M0 = fg6.M0(i13, null);
                }
                uk5Var2.u(M0);
                uk5Var2.d = 5000L;
                if (t7Var3 != null) {
                    i16 = 42;
                } else {
                    i16 = -8;
                }
                uk5Var2.o(1.0f, -(i16 + 20));
                uk5Var2.r0 = new ih(uk5Var2, (byte) 0);
                qy0 qy0Var4 = qy0Var3;
                qy0Var4.b.setClipToPadding(false);
                qy0Var4.b.setClipChildren(false);
                qy0Var4.b.addView(uk5Var2, n0f.d(-1, 200.0f, 48, 0.0f, -194.0f, 0.0f, 0.0f));
                uk5Var2.w();
            }
        });
        return in6Var;
    }

    public static in6 I(Context context, long j, vj vjVar, nvb nvbVar) {
        return H(context, j, -1L, 0, false, vjVar, null, new uj(nvbVar), nvbVar);
    }

    public static void J(Context context, long j, vj vjVar) {
        H(context, j, -1L, 0, false, vjVar, null, new uj(null), null);
    }

    public static AlertDialog$Builder K(Context context, String str, String str2) {
        return L(context, str, str2, null, null, null);
    }

    public static AlertDialog$Builder L(Context context, String str, String str2, String str3, Runnable runnable, nvb nvbVar) {
        if (context == null || str2 == null) {
            return null;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nvbVar, context);
        if (str == null) {
            str = fg6.M0(2131689472, null);
        }
        wd wdVar = alertDialog$Builder.a;
        wdVar.S = str;
        wdVar.U = str2;
        if (str3 == null) {
            alertDialog$Builder.j(fg6.M0(2131747506, null), null);
            return alertDialog$Builder;
        }
        alertDialog$Builder.g(fg6.M0(2131752563, null), null);
        alertDialog$Builder.j(str3, new he(runnable, (byte) 3));
        return alertDialog$Builder;
    }

    public static wd M(Context context, nvb nvbVar, String str, CharSequence charSequence, String str2, Runnable runnable) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nvbVar, context);
        wd wdVar = alertDialog$Builder.a;
        wdVar.S = str;
        wdVar.U = charSequence;
        alertDialog$Builder.j(str2, new he(runnable, (byte) 4));
        alertDialog$Builder.g(fg6.M0(2131752563, null), null);
        return wdVar;
    }

    public static o8 N(e eVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, View view, float f, float f2) {
        if (view != null) {
            o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
            o8Var.e = true;
            o8Var.c = (short) 220;
            o8Var.setOutsideTouchable(true);
            o8Var.setClippingEnabled(true);
            o8Var.setAnimationStyle(2131755192);
            o8Var.setFocusable(true);
            actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(ul.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(ul.M(1000.0f), Integer.MIN_VALUE));
            o8Var.setInputMethodMode(2);
            o8Var.getContentView().setFocusableInTouchMode(true);
            float f3 = 0.0f;
            View view2 = view;
            float f4 = 0.0f;
            while (view2 != view.getRootView()) {
                f3 += view2.getX();
                f4 += view2.getY();
                view2 = (View) view2.getParent();
                if (view2 == null) {
                    break;
                }
            }
            o8Var.showAtLocation(view.getRootView(), 0, (int) ((f3 + f) - (actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth() / 2.0f)), (int) ((f4 + f2) - (actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight() / 2.0f)));
            o8Var.b();
            return o8Var;
        }
        return null;
    }

    public static void O(Context context, e eVar, String str, String str2, String str3, String str4, int i, String str5, nvb nvbVar, ek7 ek7Var) {
        View view;
        nvb b1 = svb.b1(nvbVar);
        Activity X = ul.X(context);
        if (X != null) {
            view = X.getCurrentFocus();
        } else {
            view = null;
        }
        wd[] wdVarArr = new wd[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, b1, context);
        wd wdVar = alertDialog$Builder.a;
        wdVar.S = str;
        wdVar.U = str2;
        ?? editTextBoldCursor = new EditTextBoldCursor(context);
        editTextBoldCursor.setTextSize(1, 16.0f);
        int i2 = svb.j5;
        qwb.X(editTextBoldCursor, i2, b1);
        qwb.D(editTextBoldCursor, svb.Mi, b1);
        editTextBoldCursor.setHint(str3);
        editTextBoldCursor.setFocusable(true);
        editTextBoldCursor.setInputType(147457);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setMaxLines(10);
        editTextBoldCursor.setPadding(ul.M(16.0f), ul.M(11.0f), ul.M(16.0f), ul.M(11.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.B(svb.q6, b1);
        if (str4 != null) {
            editTextBoldCursor.setText(str4);
        }
        editTextBoldCursor.setOnEditorActionListener(new pf(editTextBoldCursor, i, ek7Var, wdVarArr, view, (byte) 0));
        editTextBoldCursor.addTextChangedListener(new ui(i, editTextBoldCursor));
        ShapeDrawable b0 = svb.b0(ul.M(22.0f), svb.r1(0.06f, svb.w0(i2, b1)));
        mwb K = qwb.K(0.06f, i2);
        editTextBoldCursor.setBackground(b0);
        qwb.j(editTextBoldCursor, b0, K, null, b1);
        LinearLayout j = to9.j(context, 1);
        j.addView((View) editTextBoldCursor, n0f.k(20.0f, 9.0f, 20.0f, 9.0f, -1, -2));
        alertDialog$Builder.b();
        alertDialog$Builder.n(j);
        wdVar.a = Math.min(ul.M(320.0f), (ul.q.x * 85) / 100);
        alertDialog$Builder.j(str5, new qf((Object) editTextBoldCursor, i, ek7Var, (byte) 0));
        alertDialog$Builder.g(fg6.M0(2131752563, null), new e((byte) 19));
        wdVarArr[0] = wdVar;
        if (eVar != null) {
            ul.W2(X, eVar.getClassGuid());
        }
        wd wdVar2 = wdVarArr[0];
        wdVar2.k0 = false;
        wdVar2.setOnDismissListener(new rf(editTextBoldCursor, eVar, X, (byte) 0));
        wdVarArr[0].setOnShowListener(new sf(editTextBoldCursor, (byte) 0));
        wdVarArr[0].show();
        editTextBoldCursor.setSelection(editTextBoldCursor.getText().length());
    }

    public static void P(Context context, e eVar, nvb nvbVar, ek7 ek7Var) {
        O(context, eVar, fg6.M0(2131744398, null), fg6.M0(2131744405, null), fg6.M0(2131744379, null), null, 12, fg6.M0(2131751711, null), nvbVar, ek7Var);
    }

    public static in6 Q(Context context, long j, final vj vjVar, nvb nvbVar, int i) {
        int i2;
        final int i3;
        int i4;
        int i5;
        int i6;
        int x0 = svb.x0(null, svb.j5, false);
        int x02 = svb.x0(null, svb.h5, false);
        svb.x0(null, svb.yj, false);
        svb.x0(null, svb.Cj, false);
        svb.x0(null, svb.E8, false);
        svb.x0(null, svb.G8, false);
        int i7 = svb.i6;
        svb.x0(null, i7, false);
        int x03 = svb.x0(null, svb.Hi, false);
        int x04 = svb.x0(null, svb.Di, false);
        svb.x0(null, svb.Fi, false);
        if (context == null) {
            return null;
        }
        final in6 in6Var = new in6(context, nvbVar);
        ((qy0) in6Var.a).u0 = false;
        final ww7 ww7Var = new ww7(context, nvbVar);
        ww7Var.setTextColor(x0);
        ww7Var.setTextOffset(ul.M(10.0f));
        ww7Var.setItemCount(5);
        final ?? ww7Var2 = new ww7(context, nvbVar);
        ww7Var2.setWrapSelectorWheel(true);
        ww7Var2.setAllItemsCount(24);
        ww7Var2.setItemCount(5);
        ww7Var2.setTextColor(x0);
        ww7Var2.setTextOffset(-ul.M(10.0f));
        final ?? ww7Var3 = new ww7(context, nvbVar);
        ww7Var3.setWrapSelectorWheel(true);
        ww7Var3.setAllItemsCount(60);
        ww7Var3.setItemCount(5);
        ww7Var3.setTextColor(x0);
        ww7Var3.setTextOffset(-ul.M(34.0f));
        oi oiVar = new oi(context, ww7Var, ww7Var2, ww7Var3, (byte) 7);
        oiVar.setOrientation(1);
        LinearLayout j2 = to9.j(context, 1);
        oiVar.addView(j2, n0f.t(-1, -2, 51, 22, 0, 22, 4));
        TextView textView = new TextView(context);
        if (i == 1) {
            i2 = 2131743969;
        } else {
            i2 = 2131746770;
        }
        textView.setText(fg6.M0(i2, null));
        textView.setTextColor(x0);
        gu2.s(textView, 1, 20.0f);
        j2.addView(textView, n0f.t(-2, -2, 51, 0, 12, 0, 0));
        textView.setOnTouchListener(new r8((byte) 2));
        TextView textView2 = new TextView(context);
        qwb.X(textView2, svb.z6, nvbVar);
        gu2.q(14.0f, 1, 2131746769, textView2, null);
        j2.addView(textView2, n0f.t(-2, -2, 51, 0, 2, 0, 0));
        textView2.setOnTouchListener(new r8((byte) 3));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        oiVar.addView(linearLayout, n0f.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        long currentTimeMillis = System.currentTimeMillis();
        final Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(currentTimeMillis);
        int i8 = calendar.get(1);
        ou2 ou2Var = qh7.s1(uic.t0).n4.i;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        final long g = ou2Var.g(timeUnit) << 1;
        final long g2 = qh7.s1(uic.t0).n4.j.g(timeUnit) - 86400;
        final zb zbVar = new zb(context, (byte) 8);
        linearLayout.addView(ww7Var, n0f.l(0.5f, 0, 270));
        ww7Var.setMinValue(0);
        ww7Var.setMaxValue(365);
        ww7Var.setWrapSelectorWheel(false);
        ww7Var.setFormatter(new me(i8, (byte) 1));
        if (i == 1) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        uw7 uw7Var = new uw7() {
            @Override
            public final void h(ww7 ww7Var4, int i9) {
                xj.g(zb.this, null, g, g2, i3, ww7Var, ww7Var2, ww7Var3);
            }
        };
        ww7Var.setOnValueChangedListener(uw7Var);
        ww7Var2.setMinValue(0);
        ww7Var2.setMaxValue(23);
        linearLayout.addView((View) ww7Var2, n0f.l(0.2f, 0, 270));
        ww7Var2.setFormatter(new e((byte) 23));
        ww7Var2.setOnValueChangedListener(uw7Var);
        ww7Var3.setMinValue(0);
        ww7Var3.setMaxValue(59);
        ww7Var3.setValue(0);
        ww7Var3.setFormatter(new e((byte) 24));
        linearLayout.addView((View) ww7Var3, n0f.l(0.3f, 0, 270));
        ww7Var3.setOnValueChangedListener(uw7Var);
        if (j > 0 && j != 2147483646) {
            long j3 = 1000 * j;
            i4 = x02;
            i5 = i7;
            calendar.setTimeInMillis(System.currentTimeMillis());
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            calendar.set(11, 0);
            int timeInMillis = (int) ((j3 - calendar.getTimeInMillis()) / 86400000);
            calendar.setTimeInMillis(j3);
            if (timeInMillis >= 0) {
                ww7Var3.setValue(calendar.get(12));
                ww7Var2.setValue(calendar.get(11));
                ww7Var.setValue(timeInMillis);
            }
        } else {
            i4 = x02;
            i5 = i7;
        }
        final boolean[] zArr = {true};
        g(zbVar, null, g, g2, i3, ww7Var, ww7Var2, ww7Var3);
        zbVar.setPadding(ul.M(34.0f), 0, ul.M(34.0f), 0);
        zbVar.setGravity(17);
        zbVar.setTextColor(x03);
        zbVar.setTextSize(1, 14.0f);
        zbVar.setTypeface(ul.o());
        zbVar.setBackground(jvb.e(x04, 8.0f));
        oiVar.addView(zbVar, n0f.t(-1, 48, 83, 16, 15, 16, 4));
        final int i9 = i3;
        zbVar.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                zArr[0] = false;
                long j4 = g;
                long j5 = g2;
                byte b = i9;
                ww7 ww7Var4 = ww7Var;
                pj pjVar = ww7Var2;
                qj qjVar = ww7Var3;
                boolean g3 = xj.g(null, null, j4, j5, b, ww7Var4, pjVar, qjVar);
                long epochMilli = LocalDate.now().plusDays(ww7Var4.getValue()).atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli();
                Calendar calendar2 = calendar;
                calendar2.setTimeInMillis(epochMilli);
                calendar2.set(11, pjVar.getValue());
                calendar2.set(12, qjVar.getValue());
                if (g3) {
                    calendar2.set(13, 0);
                }
                vjVar.B((int) (calendar2.getTimeInMillis() / 1000), 0, true);
                ((qy0) in6Var.a).w0.run();
            }
        });
        b7f.b(zbVar, 0.02f, 1.2f);
        zb zbVar2 = new zb(context, (byte) 9);
        zbVar2.setPadding(ul.M(34.0f), 0, ul.M(34.0f), 0);
        zbVar2.setGravity(17);
        if (i == 1) {
            i6 = 2131748215;
        } else {
            i6 = 2131746767;
        }
        zbVar2.setText(fg6.M0(i6, null));
        zbVar2.setTextColor(x04);
        zbVar2.setTextSize(1, 14.0f);
        int M = ul.M(8.0f);
        int i10 = svb.d6;
        int x05 = svb.x0(null, i10, false);
        int x06 = svb.x0(null, i5, false);
        kg0 i0 = svb.i0(M, M, M, M, x05, x06, x06);
        mwb M2 = qwb.M(i10);
        mwb M3 = qwb.M(i5);
        zbVar2.setBackground(i0);
        qwb.j(zbVar2, i0, M2, M3, null);
        oiVar.addView(zbVar2, n0f.t(-1, 48, 83, 16, 0, 16, 16));
        zbVar2.setOnClickListener(new c0(zArr, vjVar, in6Var, (byte) 3));
        b7f.b(zbVar2, 0.02f, 1.2f);
        qy0 qy0Var = (qy0) in6Var.a;
        qy0Var.N = oiVar;
        qy0Var.show();
        qy0Var.setOnDismissListener(new h5(zArr));
        qy0Var.o0(i4);
        qy0Var.G(i4);
        return in6Var;
    }

    public static wd R(e eVar, nvb nvbVar) {
        URLSpan[] uRLSpanArr;
        if (eVar == null || eVar.getParentActivity() == null) {
            return null;
        }
        db6 db6Var = new db6(eVar.getParentActivity(), eVar.getResourceProvider());
        SpannableString spannableString = new SpannableString(Html.fromHtml(fg6.M0(2131753970, null).replace("\n", "<br>")));
        for (URLSpan uRLSpan : (URLSpan[]) spannableString.getSpans(0, spannableString.length(), URLSpan.class)) {
            int spanStart = spannableString.getSpanStart(uRLSpan);
            int spanEnd = spannableString.getSpanEnd(uRLSpan);
            spannableString.removeSpan(uRLSpan);
            spannableString.setSpan(new jj(uRLSpan.getURL(), eVar), spanStart, spanEnd, 0);
        }
        db6Var.setText(spannableString);
        db6Var.setTextSize(1, 16.0f);
        qwb.G(db6Var, svb.k5, nvbVar);
        qwb.C(db6Var, svb.l5, nvbVar);
        db6Var.setPadding(ul.M(23.0f), 0, ul.M(23.0f), 0);
        db6Var.setMovementMethod(new ql((byte) 0));
        qwb.X(db6Var, svb.j5, nvbVar);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nvbVar, eVar.getParentActivity());
        alertDialog$Builder.n(db6Var);
        String M0 = fg6.M0(2131753971, null);
        wd wdVar = alertDialog$Builder.a;
        wdVar.S = M0;
        alertDialog$Builder.j(fg6.M0(2131753969, null), new i6(eVar, (byte) 3));
        alertDialog$Builder.g(fg6.M0(2131752563, null), null);
        return wdVar;
    }

    public static AlertDialog$Builder S(Context context, TLRPC.EncryptedChat encryptedChat, nvb nvbVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nvbVar, context);
        alertDialog$Builder.a.S = fg6.M0(2131748331, null);
        ww7 ww7Var = new ww7(context, null);
        ww7Var.setMinValue(0);
        ww7Var.setMaxValue(20);
        int i = encryptedChat.ttl;
        if (i > 0 && i < 16) {
            ww7Var.setValue(i);
        } else if (i == 30) {
            ww7Var.setValue(16);
        } else if (i == 60) {
            ww7Var.setValue(17);
        } else if (i == 3600) {
            ww7Var.setValue(18);
        } else if (i == 86400) {
            ww7Var.setValue(19);
        } else if (i == 604800) {
            ww7Var.setValue(20);
        } else if (i == 0) {
            ww7Var.setValue(0);
        }
        ww7Var.setFormatter(new pg((byte) 8));
        alertDialog$Builder.n(ww7Var);
        alertDialog$Builder.g(fg6.M0(2131751312, null), new o(encryptedChat, ww7Var, (byte) 9));
        return alertDialog$Builder;
    }

    public static void T(e eVar, int i, rvb rvbVar, qvb qvbVar) {
        qvb qvbVar2;
        int i2;
        String str;
        if (eVar.getParentActivity() == null) {
            return;
        }
        Activity parentActivity = eVar.getParentActivity();
        ?? editTextBoldCursor = new EditTextBoldCursor(parentActivity);
        String str2 = null;
        editTextBoldCursor.setBackground(null);
        qwb.F(editTextBoldCursor, svb.u5, svb.v5, svb.q7, null);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
        alertDialog$Builder.a.S = fg6.M0(2131748002, null);
        alertDialog$Builder.g(fg6.M0(2131752563, null), null);
        alertDialog$Builder.j(fg6.M0(2131751711, null), new dma((byte) 0));
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        TextView textView = new TextView(parentActivity);
        if (i != 0) {
            textView.setText(ul.U2(fg6.M0(2131751072, null)));
        } else {
            textView.setText(fg6.M0(2131751073, null));
        }
        textView.setTextSize(1, 16.0f);
        textView.setPadding(ul.M(23.0f), ul.M(12.0f), ul.M(23.0f), ul.M(6.0f));
        int i3 = svb.j5;
        qwb.X(textView, i3, null);
        linearLayout.addView(textView, n0f.o(-1, -2));
        editTextBoldCursor.setTextSize(1, 16.0f);
        qwb.X(editTextBoldCursor, i3, null);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setInputType(16385);
        editTextBoldCursor.setGravity(51);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.B(svb.G6, null);
        editTextBoldCursor.setCursorSize(ul.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setPadding(0, ul.M(4.0f), 0, 0);
        linearLayout.addView((View) editTextBoldCursor, n0f.t(-1, 36, 51, 24, 6, 24, 0));
        editTextBoldCursor.setOnEditorActionListener(new ai((byte) 0));
        List asList = Arrays.asList("Ancient", "Antique", "Autumn", "Baby", "Barely", "Baroque", "Blazing", "Blushing", "Bohemian", "Bubbly", "Burning", "Buttered", "Classic", "Clear", "Cool", "Cosmic", "Cotton", "Cozy", "Crystal", "Dark", "Daring", "Darling", "Dawn", "Dazzling", "Deep", "Deepest", "Delicate", "Delightful", "Divine", "Double", "Downtown", "Dreamy", "Dusky", "Dusty", "Electric", "Enchanted", "Endless", "Evening", "Fantastic", "Flirty", "Forever", "Frigid", "Frosty", "Frozen", "Gentle", "Heavenly", "Hyper", "Icy", "Infinite", "Innocent", "Instant", "Luscious", "Lunar", "Lustrous", "Magic", "Majestic", "Mambo", "Midnight", "Millenium", "Morning", "Mystic", "Natural", "Neon", "Night", "Opaque", "Paradise", "Perfect", "Perky", "Polished", "Powerful", "Rich", "Royal", "Sheer", "Simply", "Sizzling", "Solar", "Sparkling", "Splendid", "Spicy", "Spring", "Stellar", "Sugared", "Summer", "Sunny", "Super", "Sweet", "Tender", "Tenacious", "Tidal", "Toasted", "Totally", "Tranquil", "Tropical", "True", "Twilight", "Twinkling", "Ultimate", "Ultra", "Velvety", "Vibrant", "Vintage", "Virtual", "Warm", "Warmest", "Whipped", "Wild", "Winsome");
        List asList2 = Arrays.asList("Ambrosia", "Attack", "Avalanche", "Blast", "Bliss", "Blossom", "Blush", "Burst", "Butter", "Candy", "Carnival", "Charm", "Chiffon", "Cloud", "Comet", "Delight", "Dream", "Dust", "Fantasy", "Flame", "Flash", "Fire", "Freeze", "Frost", "Glade", "Glaze", "Gleam", "Glimmer", "Glitter", "Glow", "Grande", "Haze", "Highlight", "Ice", "Illusion", "Intrigue", "Jewel", "Jubilee", "Kiss", "Lights", "Lollypop", "Love", "Luster", "Madness", "Matte", "Mirage", "Mist", "Moon", "Muse", "Myth", "Nectar", "Nova", "Parfait", "Passion", "Pop", "Rain", "Reflection", "Rhapsody", "Romance", "Satin", "Sensation", "Silk", "Shine", "Shadow", "Shimmer", "Sky", "Spice", "Star", "Sugar", "Sunrise", "Sunset", "Sun", "Twist", "Unbound", "Velvet", "Vibrant", "Waters", "Wine", "Wink", "Wonder", "Zone");
        HashMap hashMap = new HashMap();
        f10.r(9306112, hashMap, "Berry", 14598550, "Brandy");
        f10.r(8391495, hashMap, "Cherry", 16744272, "Coral");
        f10.r(14372985, hashMap, "Cranberry", 14423100, "Crimson");
        f10.r(14725375, hashMap, "Mauve", 16761035, "Pink");
        f10.r(16711680, hashMap, "Red", 16711807, "Rose");
        f10.r(8406555, hashMap, "Russet", 16720896, "Scarlet");
        f10.r(15856113, hashMap, "Seashell", 16724889, "Strawberry");
        f10.r(16760576, hashMap, "Amber", 15438707, "Apricot");
        f10.r(16508850, hashMap, "Banana", 10601738, "Citrus");
        f10.r(11560192, hashMap, "Ginger", 16766720, "Gold");
        f10.r(16640272, hashMap, "Lemon", 16753920, "Orange");
        f10.r(16770484, hashMap, "Peach", 16739155, "Persimmon");
        f10.r(14996514, hashMap, "Sunflower", 15893760, "Tangerine");
        f10.r(16763004, hashMap, "Topaz", 16776960, "Yellow");
        f10.r(3688720, hashMap, "Clover", 8628829, "Cucumber");
        f10.r(5294200, hashMap, "Emerald", 11907932, "Olive");
        f10.r(65280, hashMap, "Green", 43115, "Jade");
        f10.r(2730887, hashMap, "Jungle", 12582656, "Lime");
        f10.r(776785, hashMap, "Malachite", 10026904, "Mint");
        f10.r(11394989, hashMap, "Moss", 3234721, "Azure");
        f10.r(255, hashMap, "Blue", 18347, "Cobalt");
        f10.r(5204422, hashMap, "Indigo", 96647, "Lagoon");
        f10.r(7461346, hashMap, "Aquamarine", 1182351, "Ultramarine");
        f10.r(128, hashMap, "Navy", 3101086, "Sapphire");
        f10.r(7788522, hashMap, "Sky", 32896, "Teal");
        f10.r(4251856, hashMap, "Turquoise", 10053324, "Amethyst");
        f10.r(5046581, hashMap, "Blackberry", 6373457, "Eggplant");
        f10.r(13148872, hashMap, "Lilac", 11894492, "Lavender");
        f10.r(13421823, hashMap, "Periwinkle", 8663417, "Plum");
        f10.r(6684825, hashMap, "Purple", 14204888, "Thistle");
        f10.r(14315734, hashMap, "Orchid", 2361920, "Violet");
        f10.r(4137225, hashMap, "Bronze", 3604994, "Chocolate");
        f10.r(8077056, hashMap, "Cinnamon", 3153694, "Cocoa");
        f10.r(7365973, hashMap, "Coffee", 7956873, "Rum");
        f10.r(5113350, hashMap, "Mahogany", 7875865, "Mocha");
        f10.r(12759680, hashMap, "Sand", 8924439, "Sienna");
        f10.r(7864585, hashMap, "Maple", 15787660, "Khaki");
        f10.r(12088115, hashMap, "Copper", 12144200, "Chestnut");
        f10.r(15653316, hashMap, "Almond", 16776656, "Cream");
        f10.r(12186367, hashMap, "Diamond", 11109127, "Honey");
        f10.r(16777200, hashMap, "Ivory", 15392968, "Pearl");
        f10.r(15725299, hashMap, "Porcelain", 13745832, "Vanilla");
        f10.r(16777215, hashMap, "White", 8421504, "Gray");
        f10.r(0, hashMap, "Black", 15266260, "Chrome");
        f10.r(3556687, hashMap, "Charcoal", 789277, "Ebony");
        f10.r(12632256, hashMap, "Silver", 16119285, "Smoke");
        f10.r(2499381, hashMap, "Steel", 5220413, "Apple");
        f10.r(8434628, hashMap, "Glacier", 16693933, "Melon");
        f10.r(12929932, hashMap, "Mulberry", 11126466, "Opal");
        hashMap.put(5547512, "Blue");
        if (qvbVar == null) {
            qvbVar2 = svb.C0().i(false);
        } else {
            qvbVar2 = qvbVar;
        }
        if (qvbVar2 == null || (i2 = qvbVar2.c) == 0) {
            i2 = ul.q(svb.r0())[0];
        }
        int red = Color.red(i2);
        int green = Color.green(i2);
        int blue = Color.blue(i2);
        int i4 = Integer.MAX_VALUE;
        for (Map.Entry entry : hashMap.entrySet()) {
            Integer num = (Integer) entry.getKey();
            int red2 = Color.red(num.intValue());
            int i5 = (red + red2) / 2;
            int i6 = red - red2;
            int green2 = green - Color.green(num.intValue());
            int blue2 = blue - Color.blue(num.intValue());
            int i7 = ((green2 << 2) * green2) + ((((i5 + 512) * i6) * i6) >> 8) + ((((767 - i5) * blue2) * blue2) >> 8);
            if (i7 < i4) {
                str2 = (String) entry.getValue();
                i4 = i7;
            }
        }
        SecureRandom secureRandom = Utilities.b;
        if (secureRandom.nextInt() % 2 == 0) {
            str = ez6.o((String) asList.get(secureRandom.nextInt(asList.size())), " ", str2, new StringBuilder());
        } else {
            str = str2 + " " + ((String) asList2.get(secureRandom.nextInt(asList2.size())));
        }
        editTextBoldCursor.setText(str);
        editTextBoldCursor.setSelection(editTextBoldCursor.length());
        sf sfVar = new sf(editTextBoldCursor, (byte) 2);
        wd wdVar = alertDialog$Builder.a;
        wdVar.setOnShowListener(sfVar);
        eVar.showDialog(wdVar);
        editTextBoldCursor.requestFocus();
        wdVar.f(-1).setOnClickListener(new bi(eVar, editTextBoldCursor, qvbVar, rvbVar, wdVar, (byte) 0));
    }

    public static void U(Activity activity, String str, int i, int i2, int i3, mkc mkcVar) {
        if (activity == null) {
            return;
        }
        int x0 = svb.x0(null, svb.j5, false);
        int x02 = svb.x0(null, svb.h5, false);
        svb.x0(null, svb.yj, false);
        svb.x0(null, svb.Cj, false);
        svb.x0(null, svb.E8, false);
        svb.x0(null, svb.G8, false);
        svb.x0(null, svb.i6, false);
        svb.x0(null, svb.Hi, false);
        svb.x0(null, svb.Di, false);
        svb.x0(null, svb.Fi, false);
        qy0 i4 = er8.i(activity, false, 1, null);
        i4.u0 = false;
        ?? ww7Var = new ww7(activity, null);
        oi oiVar = new oi(activity, ww7Var);
        oiVar.setOrientation(0);
        oiVar.setWeightSum(1.0f);
        ww7Var.setAllItemsCount(24);
        ww7Var.setItemCount(5);
        ww7Var.setTextColor(x0);
        ww7Var.setGravity(5);
        ww7Var.setTextOffset(-ul.M(12.0f));
        ?? ww7Var2 = new ww7(activity, null);
        ww7Var2.setWrapSelectorWheel(true);
        ww7Var2.setAllItemsCount(60);
        ww7Var2.setItemCount(5);
        ww7Var2.setTextColor(x0);
        ww7Var2.setGravity(3);
        ww7Var2.setTextOffset(ul.M(12.0f));
        final xg xgVar = new xg(i2, i3, (ni) ww7Var, (pi) ww7Var2, i, oiVar);
        oiVar.addView((View) ww7Var, n0f.l(0.5f, 0, 270));
        ww7Var.setFormatter(new pg((byte) 9));
        ww7Var.setOnValueChangedListener(new uw7() {
            @Override
            public final void h(ww7 ww7Var3, int i5) {
                byte b = r2;
                xg xgVar2 = xgVar;
                switch (b) {
                    case 0:
                        xgVar2.a(Boolean.TRUE);
                        return;
                    default:
                        xgVar2.a(Boolean.TRUE);
                        return;
                }
            }
        });
        oiVar.addView((View) ww7Var2, n0f.l(0.5f, 0, 270));
        ww7Var2.setFormatter(new pg((byte) 10));
        ww7Var2.setOnValueChangedListener(new uw7() {
            @Override
            public final void h(ww7 ww7Var3, int i5) {
                byte b = r2;
                xg xgVar2 = xgVar;
                switch (b) {
                    case 0:
                        xgVar2.a(Boolean.TRUE);
                        return;
                    default:
                        xgVar2.a(Boolean.TRUE);
                        return;
                }
            }
        });
        xgVar.a(Boolean.FALSE);
        qi qiVar = new qi(activity, ww7Var, ww7Var2);
        qiVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(activity);
        TextView textView = new TextView(activity);
        textView.setText(str);
        textView.setTextColor(x0);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(ul.o());
        frameLayout.addView(textView, n0f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new r8((byte) 8));
        qiVar.addView(frameLayout, n0f.t(-1, -2, 51, 22, 0, 0, 4));
        qiVar.addView(oiVar, n0f.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        g61 g61Var = new g61(null, activity, true);
        g61Var.setRoundRadius(24);
        g61Var.i(fg6.M0(2131745345, null), false, true);
        g61Var.setOnClickListener(new g5(r1, (byte) 1));
        qiVar.addView(g61Var, n0f.t(-1, 48, 0, 16, 12, 16, 12));
        i4.N = qiVar;
        i4.show();
        i4.setOnDismissListener(new rf(mkcVar, ww7Var, ww7Var2, (byte) 1));
        i4.o0(x02);
        i4.G(x02);
        qy0[] qy0VarArr = {i4};
    }

    public static wd V(Activity activity, final long j, final long j2, String str, final Runnable runnable, nvb nvbVar) {
        String[] strArr;
        boolean z;
        final String str2 = str;
        SharedPreferences sharedPreferences = qh7.s1(uic.t0).Z3;
        boolean z2 = true;
        final int[] iArr = new int[1];
        if (j != 0) {
            int i = sharedPreferences.getInt(str2, 0);
            iArr[0] = i;
            if (i == 3) {
                iArr[0] = 2;
            } else if (i == 2) {
                iArr[0] = 3;
            }
            strArr = new String[]{fg6.M0(2131743210, null), fg6.M0(2131745039, null), fg6.M0(2131748467, null), fg6.M0(2131743209, null)};
        } else {
            int i2 = sharedPreferences.getInt(str2, 0);
            iArr[0] = i2;
            if (i2 == 0) {
                iArr[0] = 1;
            } else if (i2 == 1) {
                iArr[0] = 2;
            } else if (i2 == 2) {
                iArr[0] = 0;
            }
            strArr = new String[]{fg6.M0(2131743209, null), fg6.M0(2131743210, null), fg6.M0(2131745039, null), fg6.M0(2131748467, null), fg6.M0(2131747496, null)};
        }
        String[] strArr2 = strArr;
        LinearLayout l = gu2.l(activity, 1);
        final AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nvbVar, activity);
        int i3 = 0;
        while (i3 < strArr2.length) {
            l99 l99Var = new l99(activity, nvbVar);
            l99Var.setPadding(ul.M(4.0f), 0, ul.M(4.0f), 0);
            l99Var.setTag(Integer.valueOf(i3));
            a(l99Var, svb.g7, svb.E5, nvbVar);
            String str3 = strArr2[i3];
            if (iArr[0] == i3) {
                z = z2;
            } else {
                z = false;
            }
            l99Var.b(str3, z);
            l.addView(l99Var);
            l99Var.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    int[] iArr2 = iArr;
                    iArr2[0] = intValue;
                    SharedPreferences.Editor edit = qh7.s1(uic.t0).Z3.edit();
                    long j3 = j;
                    int i4 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                    String str4 = str2;
                    if (i4 != 0) {
                        int i5 = iArr2[0];
                        if (i5 == 0) {
                            edit.putInt(str4, 0);
                        } else if (i5 == 1) {
                            edit.putInt(str4, 1);
                        } else if (i5 == 2) {
                            edit.putInt(str4, 3);
                        } else if (i5 == 3) {
                            edit.putInt(str4, 2);
                        }
                        xv7.n(uic.t0).f(j3, j2);
                    } else {
                        int i6 = iArr2[0];
                        if (i6 == 0) {
                            edit.putInt(str4, 2);
                        } else if (i6 == 1) {
                            edit.putInt(str4, 0);
                        } else if (i6 == 2) {
                            edit.putInt(str4, 1);
                        } else if (i6 == 3) {
                            edit.putInt(str4, 3);
                        } else if (i6 == 4) {
                            edit.putInt(str4, 4);
                        }
                        if (str4.equals("vibrate_channel")) {
                            xv7.n(uic.t0).g(2);
                        } else if (str4.equals("vibrate_group")) {
                            xv7.n(uic.t0).g(0);
                        } else {
                            boolean equals = str4.equals("vibrate_react");
                            int i7 = uic.t0;
                            if (equals) {
                                xv7.n(i7).g(4);
                            } else {
                                xv7.n(i7).g(1);
                            }
                        }
                    }
                    edit.commit();
                    alertDialog$Builder.a.J0.run();
                    runnable.run();
                }
            });
            i3++;
            str2 = str;
            z2 = true;
        }
        String M0 = fg6.M0(2131743211, null);
        wd wdVar = alertDialog$Builder.a;
        wdVar.S = M0;
        alertDialog$Builder.n(l);
        alertDialog$Builder.j(fg6.M0(2131752563, null), null);
        return wdVar;
    }

    public static wd W(Context context, nvb nvbVar, String[] strArr, int i, String str, String str2, pv2 pv2Var) {
        nvb nvbVar2;
        boolean z;
        int i2;
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            for (String str3 : strArr) {
                if (activity.checkSelfPermission(str3) != 0 && activity.shouldShowRequestPermissionRationale(str3)) {
                    nvbVar2 = nvbVar;
                    z = true;
                    break;
                }
            }
        }
        nvbVar2 = nvbVar;
        z = false;
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nvbVar2, context);
        int i3 = svb.L5;
        alertDialog$Builder.l(i, 72, svb.x0(null, i3, false), null);
        alertDialog$Builder.m(i3, null);
        if (z) {
            str = str2;
        }
        SpannableStringBuilder U2 = ul.U2(str);
        wd wdVar = alertDialog$Builder.a;
        wdVar.U = U2;
        if (z) {
            i2 = 2131746975;
        } else {
            i2 = 2131752883;
        }
        alertDialog$Builder.j(fg6.M0(i2, null), new og(z, context, atomicBoolean, pv2Var, (byte) 0));
        alertDialog$Builder.g(fg6.M0(2131752878, null), new o(atomicBoolean, pv2Var, (byte) 6));
        wdVar.setOnDismissListener(new vf(atomicBoolean, pv2Var, (byte) 1));
        return wdVar;
    }

    public static void X(int i, long j, int i2, mkc mkcVar) {
        Y(i, j, i2, mkcVar, 0L);
    }

    public static boolean Y(final int r24, final long r25, int r27, defpackage.mkc r28, long r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xj.Y(int, long, int, mkc, long):boolean");
    }

    public static boolean Z(int i, ArrayList arrayList, int i2, mkc mkcVar) {
        nvb b83Var;
        nvb nvbVar;
        if (arrayList.isEmpty()) {
            mkcVar.a(new HashMap());
            return false;
        }
        HashMap hashMap = new HashMap();
        int size = arrayList.size();
        long j = 0;
        int i3 = 0;
        int i4 = 0;
        long j2 = 0;
        boolean z = true;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            Long l = (Long) obj;
            int i5 = i3;
            long longValue = l.longValue();
            long M1 = qh7.s1(i).M1(longValue);
            if (M1 <= j && longValue > j) {
                M1 = ai3.j(qh7.s1(i).P2(longValue));
            }
            hashMap.put(l, Long.valueOf(M1));
            j2 += M1;
            long j3 = j;
            x4b.v(i, false).P.put(l, Integer.valueOf(i2));
            int i6 = (M1 > j3 ? 1 : (M1 == j3 ? 0 : -1));
            if (i6 > 0) {
                i5++;
            }
            if (i6 > 0 && z && qh7.s1(i).a4.getLong(er8.n(longValue, "ask_paid_message_", "_price"), j3) < M1) {
                z = false;
            }
            i3 = i5;
            j = 0;
        }
        int i7 = i3;
        long max = j2 * Math.max(1, i2);
        if (!z && max > 0) {
            Activity v0 = ul.v0();
            e S = LaunchActivity.S();
            if (!PhotoViewer.r0().V0()) {
                if (S != null) {
                    if (!S.hasShownSheet()) {
                        b83Var = S.getResourceProvider();
                        nvbVar = b83Var;
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append((CharSequence) ul.U2(fg6.H(',', "MessageLockedStarsConfirmMessageMulti1", i7)));
                        spannableStringBuilder.append((CharSequence) " ");
                        spannableStringBuilder.append((CharSequence) ul.U2(fg6.K("MessageLockedStarsConfirmMessageMulti2", (int) max, ',', fg6.H(',', "MessageLockedStarsConfirmMessageMulti2Messages", Math.max(1, i7) * i2))));
                        f0(v0, fg6.M0(2131748298, null), spannableStringBuilder, fg6.M0(2131748311, null), fg6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new ze(i, max, nvbVar, mkcVar, v0, arrayList, hashMap), nvbVar, true);
                        return true;
                    }
                } else {
                    nvbVar = null;
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                    spannableStringBuilder2.append((CharSequence) ul.U2(fg6.H(',', "MessageLockedStarsConfirmMessageMulti1", i7)));
                    spannableStringBuilder2.append((CharSequence) " ");
                    spannableStringBuilder2.append((CharSequence) ul.U2(fg6.K("MessageLockedStarsConfirmMessageMulti2", (int) max, ',', fg6.H(',', "MessageLockedStarsConfirmMessageMulti2Messages", Math.max(1, i7) * i2))));
                    f0(v0, fg6.M0(2131748298, null), spannableStringBuilder2, fg6.M0(2131748311, null), fg6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new ze(i, max, nvbVar, mkcVar, v0, arrayList, hashMap), nvbVar, true);
                    return true;
                }
            }
            b83Var = new b83();
            nvbVar = b83Var;
            SpannableStringBuilder spannableStringBuilder22 = new SpannableStringBuilder();
            spannableStringBuilder22.append((CharSequence) ul.U2(fg6.H(',', "MessageLockedStarsConfirmMessageMulti1", i7)));
            spannableStringBuilder22.append((CharSequence) " ");
            spannableStringBuilder22.append((CharSequence) ul.U2(fg6.K("MessageLockedStarsConfirmMessageMulti2", (int) max, ',', fg6.H(',', "MessageLockedStarsConfirmMessageMulti2Messages", Math.max(1, i7) * i2))));
            f0(v0, fg6.M0(2131748298, null), spannableStringBuilder22, fg6.M0(2131748311, null), fg6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new ze(i, max, nvbVar, mkcVar, v0, arrayList, hashMap), nvbVar, true);
            return true;
        }
        mkcVar.a(hashMap);
        return false;
    }

    public static void a(l99 l99Var, int i, int i2, nvb nvbVar) {
        for (int i3 = 0; i3 < l99Var.getChildCount(); i3++) {
            View childAt = l99Var.getChildAt(i3);
            if (childAt instanceof RadioButton) {
                qwb.O((RadioButton) childAt, i, i2, nvbVar);
                return;
            }
        }
        l99Var.a(svb.w0(i, nvbVar), svb.w0(i2, nvbVar));
    }

    public static boolean a0(int i, long j) {
        long M1 = qh7.s1(i).M1(j);
        if (M1 <= 0 && j > 0) {
            M1 = ai3.j(qh7.s1(i).P2(j));
        }
        if (M1 > 0 && M1 > qh7.s1(i).a4.getLong(er8.n(j, "ask_paid_message_", "_price"), 0L)) {
            return true;
        }
        return false;
    }

    public static void b(ww7 ww7Var, ww7 ww7Var2, ww7 ww7Var3) {
        int i;
        int i2;
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(1375315200000L);
        int i3 = 1;
        int i4 = calendar.get(1);
        int i5 = calendar.get(2);
        int i6 = calendar.get(5);
        calendar.setTimeInMillis(System.currentTimeMillis());
        int i7 = calendar.get(1);
        int i8 = calendar.get(2);
        int i9 = calendar.get(5);
        ww7Var3.setMaxValue(i7);
        ww7Var3.setMinValue(i4);
        int value = ww7Var3.getValue();
        if (value == i7) {
            i = i8;
        } else {
            i = 11;
        }
        ww7Var2.setMaxValue(i);
        if (value == i4) {
            i2 = i5;
        } else {
            i2 = 0;
        }
        ww7Var2.setMinValue(i2);
        int value2 = ww7Var2.getValue();
        calendar.set(1, value);
        calendar.set(2, value2);
        int actualMaximum = calendar.getActualMaximum(5);
        if (value == i7 && value2 == i8) {
            actualMaximum = Math.min(i9, actualMaximum);
        }
        ww7Var.setMaxValue(actualMaximum);
        if (value == i4 && value2 == i5) {
            i3 = i6;
        }
        ww7Var.setMinValue(i3);
    }

    public static void b0(wj wjVar, wd wdVar, e eVar) {
        if (eVar.getParentActivity() != null) {
            ul.v1(wjVar);
            String obj = wjVar.getText().toString();
            int i = svb.a;
            rvb rvbVar = new rvb();
            File h = a.h();
            rvbVar.b = new File(h, "theme" + Utilities.b.nextLong() + ".attheme").getAbsolutePath();
            rvbVar.a = obj;
            svb.g0 = svb.a1(svb.I.j0);
            rvbVar.F = uic.t0;
            svb.x1(rvbVar, true, true, false);
            yt7.e().k(yt7.t4, new Object[0]);
            new ThemeEditorView().d(eVar.getParentActivity(), rvbVar);
            wdVar.dismiss();
            SharedPreferences e1 = qh7.e1();
            if (e1.getBoolean("themehint", false)) {
                return;
            }
            e1.edit().putBoolean("themehint", true).commit();
            try {
                Toast.makeText(eVar.getParentActivity(), fg6.M0(2131751668, null), 1).show();
            } catch (Exception e) {
                if4.g(e, true);
            }
        }
    }

    public static long c(g61 g61Var, ww7 ww7Var, ww7 ww7Var2, ww7 ww7Var3, ww7 ww7Var4) {
        long currentTimeMillis = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(currentTimeMillis);
        int i = 1;
        int i2 = calendar.get(1);
        int value = ((ww7Var2.getValue() - 120) / 12) + i2;
        calendar.clear();
        calendar.set(1, value);
        calendar.set(2, (ww7Var2.getValue() - 120) % 12);
        ww7Var.setMinValue(1);
        ww7Var.setMaxValue(calendar.getActualMaximum(5));
        int value2 = ww7Var.getValue();
        int value3 = ww7Var3.getValue();
        int value4 = ww7Var4.getValue();
        calendar.set(5, value2);
        calendar.set(11, value3);
        calendar.set(12, value4);
        long timeInMillis = calendar.getTimeInMillis();
        calendar.setTimeInMillis(timeInMillis);
        if (g61Var != null) {
            if (value2 == 0) {
                i = 0;
            } else if (i2 != value) {
                i = 2;
            }
            g61Var.setText(fg6.D0().w0(i + 9).format(timeInMillis));
        }
        return timeInMillis;
    }

    public static defpackage.wd c0(final int r23, org.telegram.tgnet.TLRPC.TL_error r24, org.telegram.ui.ActionBar.e r25, org.telegram.tgnet.TLObject r26, java.lang.Object... r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xj.c0(int, org.telegram.tgnet.TLRPC$TL_error, org.telegram.ui.ActionBar.e, org.telegram.tgnet.TLObject, java.lang.Object[]):wd");
    }

    public static void d(ww7 ww7Var, ww7 ww7Var2, ww7 ww7Var3) {
        int i;
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(System.currentTimeMillis());
        int i2 = 1;
        int i3 = calendar.get(1);
        int i4 = calendar.get(2);
        int i5 = calendar.get(5);
        ww7Var3.setMinValue(i3);
        int value = ww7Var3.getValue();
        if (value == i3) {
            i = i4;
        } else {
            i = 0;
        }
        ww7Var2.setMinValue(i);
        int value2 = ww7Var2.getValue();
        if (value == i3 && value2 == i4) {
            i2 = i5;
        }
        ww7Var.setMinValue(i2);
    }

    public static void d0(Context context, nvb nvbVar, String str, TLRPC.WebPage webPage, final mkc mkcVar, x72 x72Var) {
        final View view;
        Activity X = ul.X(context);
        if (X != null) {
            view = X.getCurrentFocus();
        } else {
            view = null;
        }
        final wd[] wdVarArr = new wd[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nvbVar, context);
        String M0 = fg6.M0(2131746828, null);
        wd wdVar = alertDialog$Builder.a;
        wdVar.S = M0;
        wdVar.U = fg6.M0(2131746829, null);
        final ?? editTextBoldCursor = new EditTextBoldCursor(context);
        editTextBoldCursor.setTextSize(1, 16.0f);
        int i = svb.j5;
        qwb.X(editTextBoldCursor, i, nvbVar);
        qwb.D(editTextBoldCursor, svb.Mi, nvbVar);
        editTextBoldCursor.setHint(fg6.M0(2131746827, null));
        editTextBoldCursor.setInputType(17);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setMaxLines(10);
        editTextBoldCursor.setSingleLine(false);
        editTextBoldCursor.setPadding(ul.M(16.0f), ul.M(13.0f), ul.M(16.0f), ul.M(13.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.B(svb.q6, nvbVar);
        if (str != null) {
            editTextBoldCursor.setText(str);
            editTextBoldCursor.setSelection(str.length());
        }
        editTextBoldCursor.setOnEditorActionListener(new TextView.OnEditorActionListener() {
            @Override
            public final boolean onEditorAction(TextView textView, int i2, KeyEvent keyEvent) {
                boolean matches;
                if (i2 != 6) {
                    return false;
                }
                bj bjVar = bj.this;
                String trim = bjVar.getText().toString().trim();
                if (TextUtils.isEmpty(trim)) {
                    matches = false;
                } else {
                    matches = xj.a.matcher(trim.trim()).matches();
                }
                if (!matches) {
                    ul.B3(bjVar);
                    return true;
                }
                mkcVar.a(trim);
                wd wdVar2 = wdVarArr[0];
                if (wdVar2 != null) {
                    wdVar2.dismiss();
                }
                View view2 = view;
                if (view2 != null) {
                    view2.requestFocus();
                }
                return true;
            }
        });
        ShapeDrawable b0 = svb.b0(ul.M(22.0f), svb.r1(0.06f, svb.w0(i, nvbVar)));
        mwb K = qwb.K(0.06f, i);
        editTextBoldCursor.setBackground(b0);
        qwb.j(editTextBoldCursor, b0, K, null, nvbVar);
        LinearLayout j = to9.j(context, 1);
        j.addView((View) editTextBoldCursor, n0f.k(24.0f, 4.0f, 24.0f, 9.0f, -1, -2));
        int i2 = m6d.f;
        if (webPage != null && (webPage.site_name != null || webPage.title != null || webPage.description != null || webPage.photo != null || webPage.document != null)) {
            m6d m6dVar = new m6d(context, nvbVar);
            m6dVar.setWebPage(webPage);
            j.addView(m6dVar, n0f.k(22.0f, 3.0f, 22.0f, 7.0f, -1, -2));
        }
        alertDialog$Builder.b();
        alertDialog$Builder.n(j);
        wdVar.a = Math.min(ul.M(320.0f), (ul.q.x * 85) / 100);
        alertDialog$Builder.j(fg6.M0(2131751312, null), new o(editTextBoldCursor, mkcVar, (byte) 8));
        alertDialog$Builder.g(fg6.M0(2131752563, null), new pg((byte) 7));
        if (x72Var != null) {
            alertDialog$Builder.h(fg6.M0(2131751556, null), new m0(x72Var, (byte) 13));
        }
        wdVarArr[0] = wdVar;
        wdVar.k0 = false;
        wdVar.setOnDismissListener(new o1(editTextBoldCursor, (byte) 2));
        wdVarArr[0].setOnShowListener(new wg(editTextBoldCursor, (byte) 0));
        wdVarArr[0].show();
        TextView textView = (TextView) wdVarArr[0].f(-3);
        if (textView != null) {
            qwb.X(textView, svb.q7, null);
        }
    }

    public static void e(TextView textView, ww7 ww7Var, zi ziVar, aj ajVar) {
        String str;
        String str2;
        int value = ww7Var.getValue();
        int value2 = ziVar.getValue();
        int value3 = ajVar.getValue();
        Calendar calendar = Calendar.getInstance();
        long currentTimeMillis = System.currentTimeMillis();
        calendar.setTimeInMillis(currentTimeMillis);
        calendar.add(6, value);
        calendar.set(11, value2);
        calendar.set(12, value3);
        calendar.set(13, 0);
        calendar.set(14, 0);
        int timeInMillis = (int) ((calendar.getTimeInMillis() - currentTimeMillis) / 1000);
        int i = timeInMillis / 86400;
        int i2 = (timeInMillis % 86400) / 3600;
        int i3 = (timeInMillis % 3600) / 60;
        String str3 = "";
        if (i <= 0) {
            str = "";
        } else {
            str = fg6.G(i, "Days", new Object[0]);
        }
        if (i2 <= 0) {
            str2 = "";
        } else {
            str2 = fg6.G(i2, "Hours", new Object[0]);
        }
        if (i3 > 0) {
            str3 = fg6.G(i3, "Minutes", new Object[0]);
        }
        textView.setText(fg6.a0(null, null, 2131746849, fg6.a0(null, null, 2131746848, str, str2, str3).trim()));
    }

    public static void e0(TLRPC.TL_error tL_error, e eVar, boolean z, boolean z2, TLObject tLObject) {
        if (tL_error != null && tL_error.code != 406 && tL_error.text != null && eVar != null && eVar.getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
            String M0 = fg6.M0(2131689472, null);
            wd wdVar = alertDialog$Builder.a;
            wdVar.S = M0;
            String str = tL_error.text;
            str.getClass();
            char c = 65535;
            switch (str.hashCode()) {
                case -2120721660:
                    if (str.equals("CHANNELS_ADMIN_LOCATED_TOO_MUCH")) {
                        c = 0;
                        break;
                    }
                    break;
                case -2012133105:
                    if (str.equals("CHANNELS_ADMIN_PUBLIC_TOO_MUCH")) {
                        c = 1;
                        break;
                    }
                    break;
                case -1763467626:
                    if (str.equals("USERS_TOO_FEW")) {
                        c = 2;
                        break;
                    }
                    break;
                case -538116776:
                    if (str.equals("USER_BLOCKED")) {
                        c = 3;
                        break;
                    }
                    break;
                case -512775857:
                    if (str.equals("USER_RESTRICTED")) {
                        c = 4;
                        break;
                    }
                    break;
                case -454039871:
                    if (str.equals("PEER_FLOOD")) {
                        c = 5;
                        break;
                    }
                    break;
                case -420079733:
                    if (str.equals("BOTS_TOO_MUCH")) {
                        c = 6;
                        break;
                    }
                    break;
                case 98635865:
                    if (str.equals("USER_KICKED")) {
                        c = 7;
                        break;
                    }
                    break;
                case 517420851:
                    if (str.equals("USER_BOT")) {
                        c = '\b';
                        break;
                    }
                    break;
                case 845559454:
                    if (str.equals("YOU_BLOCKED_USER")) {
                        c = '\t';
                        break;
                    }
                    break;
                case 916342611:
                    if (str.equals("USER_ADMIN_INVALID")) {
                        c = '\n';
                        break;
                    }
                    break;
                case 1047173446:
                    if (str.equals("CHAT_ADMIN_BAN_REQUIRED")) {
                        c = 11;
                        break;
                    }
                    break;
                case 1167301807:
                    if (str.equals("USERS_TOO_MUCH")) {
                        c = '\f';
                        break;
                    }
                    break;
                case 1227003815:
                    if (str.equals("USER_ID_INVALID")) {
                        c = '\r';
                        break;
                    }
                    break;
                case 1253103379:
                    if (str.equals("ADMINS_TOO_MUCH")) {
                        c = 14;
                        break;
                    }
                    break;
                case 1355367367:
                    if (str.equals("CHANNELS_TOO_MUCH")) {
                        c = 15;
                        break;
                    }
                    break;
                case 1377621075:
                    if (str.equals("USER_CHANNELS_TOO_MUCH")) {
                        c = 16;
                        break;
                    }
                    break;
                case 1623167701:
                    if (str.equals("USER_NOT_MUTUAL_CONTACT")) {
                        c = 17;
                        break;
                    }
                    break;
                case 1754587486:
                    if (str.equals("CHAT_ADMIN_INVITE_REQUIRED")) {
                        c = 18;
                        break;
                    }
                    break;
                case 1916725894:
                    if (str.equals("USER_PRIVACY_RESTRICTED")) {
                        c = 19;
                        break;
                    }
                    break;
                case 1965565720:
                    if (str.equals("USER_ALREADY_PARTICIPANT")) {
                        c = 20;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    wdVar.U = fg6.M0(2131748502, null);
                    break;
                case 1:
                    wdVar.U = fg6.M0(2131746267, null);
                    break;
                case 2:
                    wdVar.U = fg6.M0(2131751706, null);
                    break;
                case 3:
                case '\b':
                case '\r':
                    if (z) {
                        wdVar.U = fg6.M0(2131752229, null);
                        break;
                    } else {
                        wdVar.U = fg6.M0(2131749136, null);
                        break;
                    }
                case 4:
                    wdVar.U = fg6.M0(2131743325, null);
                    break;
                case 5:
                    wdVar.U = fg6.M0(2131747805, null);
                    alertDialog$Builder.g(fg6.M0(2131748075, null), new i6(eVar, (byte) 2));
                    break;
                case 6:
                    if (z) {
                        wdVar.U = fg6.M0(2131752227, null);
                        break;
                    } else {
                        wdVar.U = fg6.M0(2131749134, null);
                        break;
                    }
                case 7:
                case 11:
                    if (tLObject instanceof TLRPC.TL_channels_inviteToChannel) {
                        wdVar.U = fg6.M0(2131754357, null);
                        break;
                    } else {
                        wdVar.U = fg6.M0(2131754470, null);
                        break;
                    }
                case '\t':
                    wdVar.U = fg6.M0(2131742342, null);
                    break;
                case '\n':
                    wdVar.U = fg6.M0(2131754458, null);
                    break;
                case '\f':
                    if (z) {
                        wdVar.U = fg6.M0(2131752230, null);
                        break;
                    } else {
                        wdVar.U = fg6.M0(2131749137, null);
                        break;
                    }
                case 14:
                    if (z) {
                        wdVar.U = fg6.M0(2131752228, null);
                        break;
                    } else {
                        wdVar.U = fg6.M0(2131749135, null);
                        break;
                    }
                case 15:
                    wdVar.S = fg6.M0(2131752241, null);
                    if (tLObject instanceof TLRPC.TL_channels_createChannel) {
                        wdVar.U = fg6.M0(2131752243, null);
                        break;
                    } else {
                        wdVar.U = fg6.M0(2131752242, null);
                        break;
                    }
                case 16:
                    wdVar.S = fg6.M0(2131752241, null);
                    wdVar.U = fg6.M0(2131743354, null);
                    break;
                case 17:
                    if (z) {
                        wdVar.U = fg6.M0(2131752226, null);
                        break;
                    } else {
                        wdVar.U = fg6.M0(2131749133, null);
                        break;
                    }
                case 18:
                    wdVar.U = fg6.M0(2131754469, null);
                    break;
                case 19:
                    if (z2) {
                        wdVar.U = fg6.M0(2131748858, null);
                        break;
                    } else if (z) {
                        wdVar.U = fg6.M0(2131748859, null);
                        break;
                    } else {
                        wdVar.U = fg6.M0(2131748856, null);
                        break;
                    }
                case 20:
                    wdVar.S = fg6.M0(2131742900, null);
                    wdVar.U = fg6.M0(2131742970, null);
                    break;
                default:
                    wdVar.U = fg6.M0(2131751063, null) + "\n" + tL_error.text;
                    break;
            }
            f10.u(null, 2131747506, alertDialog$Builder, null);
        }
    }

    public static void f(int i, TLRPC.Chat chat, TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers) {
        TLRPC.User user;
        if (tL_messages_invitedUsers != null && !tL_messages_invitedUsers.missing_invitees.isEmpty() && chat != null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            ArrayList<TLRPC.TL_missingInvitee> arrayList4 = tL_messages_invitedUsers.missing_invitees;
            int size = arrayList4.size();
            int i2 = 0;
            while (i2 < size) {
                TLRPC.TL_missingInvitee tL_missingInvitee = arrayList4.get(i2);
                i2++;
                TLRPC.TL_missingInvitee tL_missingInvitee2 = tL_missingInvitee;
                if (tL_messages_invitedUsers.updates != null) {
                    for (int i3 = 0; i3 < tL_messages_invitedUsers.updates.users.size(); i3++) {
                        user = tL_messages_invitedUsers.updates.users.get(i3);
                        if (user.id == tL_missingInvitee2.user_id) {
                            break;
                        }
                    }
                }
                user = null;
                if (user == null) {
                    user = qh7.s1(i).X1(Long.valueOf(tL_missingInvitee2.user_id));
                }
                if (user != null) {
                    arrayList.add(user);
                    if (tL_missingInvitee2.premium_required_for_pm) {
                        arrayList2.add(Long.valueOf(user.id));
                    }
                    if (tL_missingInvitee2.premium_would_allow_invite) {
                        arrayList3.add(Long.valueOf(user.id));
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                ul.f3(new hc7(i, chat, arrayList, arrayList2, arrayList3, (byte) 1), 200L);
            }
        }
    }

    public static wd f0(Activity activity, String str, CharSequence charSequence, CharSequence charSequence2, String str2, mkc mkcVar, nvb nvbVar, boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int M;
        if (activity == null) {
            mkcVar.a(Boolean.FALSE);
            return null;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nvbVar, activity);
        ni2[] ni2VarArr = new ni2[1];
        boolean[] zArr = {false};
        zb zbVar = new zb(activity, (byte) 10);
        yt7.i(zbVar);
        qwb.X(zbVar, svb.j5, nvbVar);
        zbVar.setTextSize(1, 16.0f);
        if (fg6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        zbVar.setGravity(i | 48);
        zbVar.setText(charSequence);
        gi giVar = new gi(activity, ni2VarArr, (byte) 1);
        wd wdVar = alertDialog$Builder.a;
        wdVar.H = (byte) 6;
        alertDialog$Builder.n(giVar);
        TextView textView = new TextView(activity);
        xg4.w(textView, svb.E8, nvbVar, 1, 20.0f);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        if (fg6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        textView.setGravity(i2 | 16);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setText(str);
        if (fg6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        giVar.addView(textView, n0f.d(-1, -2.0f, i3 | 48, 24.0f, 8.0f, 24.0f, 0.0f));
        if (fg6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        giVar.addView(zbVar, n0f.d(-2, -2.0f, i4 | 48, 24.0f, 48.0f, 24.0f, 6.0f));
        if (!TextUtils.isEmpty(charSequence2)) {
            ni2 ni2Var = new ni2(1, nvbVar, activity);
            ni2VarArr[0] = ni2Var;
            int i7 = svb.i6;
            kg0 f0 = svb.f0(svb.w0(i7, nvbVar), 7, ul.M(12.0f));
            mwb M2 = qwb.M(i7);
            ni2Var.setBackground(f0);
            qwb.j(ni2Var, f0, null, M2, nvbVar);
            ni2VarArr[0].setMultiline(true);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ni2VarArr[0].getCheckBoxView().getLayoutParams();
            layoutParams.topMargin = 0;
            if (fg6.a0) {
                i5 = 5;
            } else {
                i5 = 3;
            }
            layoutParams.gravity = i5 | 16;
            ni2VarArr[0].getCheckBoxView().setLayoutParams(layoutParams);
            ni2VarArr[0].e(charSequence2, "", false, false, false);
            ni2 ni2Var2 = ni2VarArr[0];
            if (fg6.a0) {
                i6 = ul.M(4.0f);
            } else {
                i6 = 0;
            }
            int M3 = ul.M(12.0f);
            if (fg6.a0) {
                M = 0;
            } else {
                M = ul.M(4.0f);
            }
            ni2Var2.setPadding(i6, M3, M, ul.M(12.0f));
            giVar.addView(ni2VarArr[0], n0f.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 0.0f));
            ni2VarArr[0].setOnClickListener(new re(zArr, (byte) 0));
        }
        alertDialog$Builder.j(str2, new se((byte) 0, mkcVar, zArr));
        alertDialog$Builder.g(fg6.M0(2131752563, null), null);
        if (z) {
            wdVar.V0 = true;
        }
        wdVar.show();
        return wdVar;
    }

    public static boolean g(TextView textView, TextView textView2, long j, long j2, int i, ww7 ww7Var, ww7 ww7Var2, ww7 ww7Var3) {
        long j3;
        int i2;
        long j4;
        int i3;
        int i4;
        int i5;
        long j5;
        int i6;
        int i7;
        boolean z;
        boolean z2;
        String G;
        int i8;
        int i9;
        int i10;
        int value = ww7Var.getValue();
        int value2 = ww7Var2.getValue();
        int value3 = ww7Var3.getValue();
        Calendar calendar = Calendar.getInstance();
        long currentTimeMillis = System.currentTimeMillis();
        calendar.setTimeInMillis(currentTimeMillis);
        int i11 = calendar.get(1);
        calendar.get(6);
        if (j2 > 0) {
            i2 = i11;
            calendar.setTimeInMillis((j2 * 1000) + currentTimeMillis);
            calendar.set(11, 23);
            calendar.set(12, 59);
            calendar.set(13, 59);
            calendar.set(14, 0);
            j3 = currentTimeMillis;
            i3 = (int) ChronoUnit.DAYS.between(Instant.ofEpochMilli(currentTimeMillis).atZone(ZoneId.systemDefault()).f(), Instant.ofEpochMilli(calendar.getTimeInMillis()).atZone(ZoneId.systemDefault()).f());
            j4 = calendar.getTimeInMillis();
            i4 = 23;
            i5 = 59;
        } else {
            j3 = currentTimeMillis;
            i2 = i11;
            j4 = j2;
            i3 = 0;
            i4 = 0;
            i5 = 0;
        }
        int i12 = i5;
        if (j > 0) {
            j5 = TimeUnit.SECONDS.toMillis(j);
        } else {
            j5 = 60000;
        }
        long j6 = j5;
        long j7 = j3 + j6;
        calendar.setTimeInMillis(j7);
        int i13 = calendar.get(11);
        int i14 = calendar.get(12);
        long j8 = j4;
        calendar.setTimeInMillis(System.currentTimeMillis());
        calendar.add(6, value);
        calendar.set(11, value2);
        calendar.set(12, value3);
        calendar.set(13, 0);
        calendar.set(14, 0);
        long timeInMillis = calendar.getTimeInMillis();
        ww7Var.setMinValue(0);
        int i15 = (j8 > 0L ? 1 : (j8 == 0L ? 0 : -1));
        if (i15 > 0) {
            ww7Var.setMaxValue(i3);
        }
        int value4 = ww7Var.getValue();
        if (value4 == 0) {
            i6 = i13;
        } else {
            i6 = 0;
        }
        ww7Var2.setMinValue(i6);
        if (i15 > 0) {
            if (value4 == i3) {
                i10 = i4;
            } else {
                i10 = 23;
            }
            ww7Var2.setMaxValue(i10);
        }
        int value5 = ww7Var2.getValue();
        if (value4 == 0 && value5 == i13) {
            i7 = i14;
        } else {
            i7 = 0;
        }
        ww7Var3.setMinValue(i7);
        if (i15 > 0) {
            if (value4 == i3 && value5 == i4) {
                i9 = i12;
            } else {
                i9 = 59;
            }
            ww7Var3.setMaxValue(i9);
        }
        int value6 = ww7Var3.getValue();
        if (timeInMillis <= j7) {
            calendar.setTimeInMillis(j7);
        } else if (i15 > 0 && timeInMillis > j8) {
            calendar.setTimeInMillis(j8);
        }
        int i16 = calendar.get(1);
        calendar.setTimeInMillis(System.currentTimeMillis());
        calendar.add(6, value4);
        calendar.set(11, value5);
        calendar.set(12, value6);
        calendar.set(13, 0);
        calendar.set(14, 0);
        long timeInMillis2 = calendar.getTimeInMillis();
        if (textView != null) {
            if (value4 == 0) {
                i8 = 0;
            } else if (i2 == i16) {
                i8 = 1;
            } else {
                i8 = 2;
            }
            textView.setText(fg6.D0().w0((i * 3) + i8).format(timeInMillis2));
        }
        if (textView2 != null) {
            int i17 = (int) ((timeInMillis2 - j3) / 1000);
            if (i17 > 86400) {
                z2 = false;
                G = fg6.G(Math.round(i17 / 86400.0f), "DaysSchedule", new Object[0]);
            } else {
                z2 = false;
                z2 = false;
                z2 = false;
                if (i17 >= 3600) {
                    G = fg6.G(Math.round(i17 / 3600.0f), "HoursSchedule", new Object[0]);
                } else if (i17 >= 60) {
                    G = fg6.G(Math.round(i17 / 60.0f), "MinutesSchedule", new Object[0]);
                } else {
                    G = fg6.G(i17, "SecondsSchedule", new Object[0]);
                }
            }
            if (textView2.getTag() != null) {
                z = true;
                Object[] objArr = new Object[1];
                objArr[z2 ? 1 : 0] = G;
                textView2.setText(fg6.a0("VoipChannelScheduleInfo", null, 2131743057, objArr));
            } else {
                z = true;
                Object[] objArr2 = new Object[1];
                objArr2[z2 ? 1 : 0] = G;
                textView2.setText(fg6.a0("VoipGroupScheduleInfo", null, 2131742936, objArr2));
            }
        } else {
            z = true;
            z2 = false;
        }
        if (timeInMillis - j3 > j6) {
            return z;
        }
        return z2;
    }

    public static void g0(org.telegram.ui.ActionBar.e r29, long r30, final org.telegram.tgnet.TLRPC.User r32, final org.telegram.tgnet.TLRPC.Chat r33, final org.telegram.tgnet.TLRPC.EncryptedChat r34, final boolean r35, org.telegram.tgnet.TLRPC.ChatFull r36, final defpackage.zj7 r37, defpackage.nvb r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xj.g0(org.telegram.ui.ActionBar.e, long, org.telegram.tgnet.TLRPC$User, org.telegram.tgnet.TLRPC$Chat, org.telegram.tgnet.TLRPC$EncryptedChat, boolean, org.telegram.tgnet.TLRPC$ChatFull, zj7, nvb):void");
    }

    public static boolean h(Context context, int i, long j, boolean z) {
        TLRPC.Chat M0;
        if (ai3.y(j) && (M0 = qh7.s1(i).M0(Long.valueOf(-j))) != null && M0.slowmode_enabled && !se2.N(M0)) {
            if (!z) {
                TLRPC.ChatFull N0 = qh7.s1(i).N0(M0.id);
                if (N0 == null) {
                    N0 = gk7.a0(i).F0(M0.id, se2.T(M0), new CountDownLatch(1), false, false, 0);
                }
                if (N0 != null && N0.slowmode_next_send_date >= ConnectionsManager.getInstance(i).getCurrentTime()) {
                    z = true;
                }
            }
            if (z) {
                K(context, M0.title, fg6.M0(2131744975, null)).o();
                return true;
            }
            return false;
        }
        return false;
    }

    public static void h0(gw1 gw1Var, k97 k97Var, long j, nvb nvbVar, nn1 nn1Var) {
        TLRPC.User user;
        TLRPC.Chat chat;
        int M;
        int M2;
        if (gw1Var.getParentActivity() != null && k97Var != null) {
            k5 accountInstance = gw1Var.getAccountInstance();
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            if (i > 0) {
                user = qh7.s1(accountInstance.a).X1(Long.valueOf(j));
            } else {
                user = null;
            }
            if (i < 0) {
                chat = qh7.s1(accountInstance.a).M0(Long.valueOf(-j));
            } else {
                chat = null;
            }
            if (user != null || chat != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nvbVar, gw1Var.getParentActivity());
                wd wdVar = alertDialog$Builder.a;
                wdVar.N0 = false;
                wdVar.O = new o1(nn1Var, (byte) 3);
                wdVar.S = fg6.M0(2131753677, null);
                if (user != null) {
                    wdVar.U = ul.U2(fg6.a0("BlockUserReplyAlert", null, 2131753671, ijc.k(user, true)));
                } else {
                    wdVar.U = ul.U2(fg6.a0("BlockUserReplyAlert", null, 2131753671, chat.title));
                }
                LinearLayout linearLayout = new LinearLayout(gw1Var.getParentActivity());
                linearLayout.setOrientation(1);
                ni2[] ni2VarArr = {new ni2(1, nvbVar, gw1Var.getParentActivity())};
                ni2VarArr[0].setBackgroundDrawable(svb.M0(false));
                ni2VarArr[0].setTag(0);
                ni2VarArr[0].e(fg6.M0(2131751460, null), "", true, false, false);
                ni2 ni2Var = ni2VarArr[0];
                if (fg6.a0) {
                    M = ul.M(16.0f);
                } else {
                    M = ul.M(8.0f);
                }
                if (fg6.a0) {
                    M2 = ul.M(8.0f);
                } else {
                    M2 = ul.M(16.0f);
                }
                ni2Var.setPadding(M, 0, M2, 0);
                linearLayout.addView(ni2VarArr[0], n0f.o(-1, -2));
                ni2VarArr[0].setOnClickListener(new xe(ni2VarArr, (byte) 1));
                alertDialog$Builder.n(linearLayout);
                alertDialog$Builder.j(fg6.M0(2131753680, null), new yh(user, accountInstance, gw1Var, chat, k97Var, ni2VarArr, nvbVar));
                alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                gw1Var.showDialog(wdVar);
                TextView textView = (TextView) wdVar.f(-1);
                if (textView != null) {
                    qwb.X(textView, svb.q7, null);
                }
            }
        }
    }

    public static wd i(Activity activity, tj tjVar) {
        if (uic.c() < 2) {
            return null;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        wd wdVar = alertDialog$Builder.a;
        ed edVar = wdVar.J0;
        wd[] wdVarArr = new wd[1];
        LinearLayout l = gu2.l(activity, 1);
        for (int i = 0; i < 4; i++) {
            if (uic.h(i).f() != null) {
                l5 l5Var = new l5(activity, false);
                l5Var.f = i;
                TLRPC.User f = uic.h(i).f();
                uc0 uc0Var = l5Var.e;
                uc0Var.q(f);
                l5Var.a.l(nx2.m(0, f.first_name, f.last_name), false);
                gf0 gf0Var = l5Var.c;
                gf0Var.getImageReceiver().d = i;
                gf0Var.g(f, uc0Var);
                l5Var.d.setVisibility(4);
                l5Var.setPadding(ul.M(14.0f), 0, ul.M(14.0f), 0);
                l5Var.setBackgroundDrawable(svb.M0(false));
                l.addView(l5Var, n0f.o(-1, 50));
                l5Var.setOnClickListener(new c0(wdVarArr, edVar, tjVar, (byte) 4));
            }
        }
        wdVar.S = fg6.M0(2131745344, null);
        alertDialog$Builder.n(l);
        alertDialog$Builder.j(fg6.M0(2131752563, null), null);
        wdVarArr[0] = wdVar;
        return wdVar;
    }

    public static void i0(Context context, int i, long j) {
        qy0 h = to9.h(1, null, context, false);
        LinearLayout j2 = to9.j(context, 1);
        j2.setPadding(ul.M(16.0f), 0, ul.M(16.0f), ul.M(8.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        j2.addView(frameLayout, n0f.t(-1, 92, 17, 0, 0, 0, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232797);
        imageView.setScaleX(2.0f);
        imageView.setScaleY(2.0f);
        frameLayout2.addView(imageView, n0f.e(-1, -1, 17));
        int M = ul.M(80.0f);
        int i2 = svb.Di;
        ShapeDrawable K = svb.K(M, svb.x0(null, i2, false));
        mwb M2 = qwb.M(i2);
        frameLayout2.setBackground(K);
        qwb.j(frameLayout2, K, M2, null, null);
        frameLayout.addView(frameLayout2, n0f.d(80, 80.0f, 1, 0.0f, 12.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        int i3 = svb.G6;
        xg4.w(textView, i3, null, 1, 20.0f);
        textView.setText(fg6.M0(2131752598, null));
        textView.setGravity(17);
        TextView m = er8.m(j2, textView, n0f.k(32.0f, 16.0f, 32.0f, 8.0f, -1, -2), context);
        qwb.X(m, i3, null);
        m.setTextSize(1, 14.0f);
        to9.r(null, null, 2131752599, new Object[]{ai3.k(i, j)}, m);
        m.setGravity(17);
        j2.addView(m, n0f.k(32.0f, 0.0f, 32.0f, 18.0f, -1, -2));
        g61 g61Var = new g61(null, context, true);
        g61Var.i(fg6.M0(2131752600, null), false, true);
        j2.addView(g61Var, n0f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 48));
        h.N = j2;
        g61Var.setOnClickListener(new xh(i, g61Var, h, j));
        h.F();
        h.show();
    }

    public static wd j(Context context, nvb nvbVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nvbVar, context);
        String M0 = fg6.M0(2131754228, null);
        wd wdVar = alertDialog$Builder.a;
        wdVar.U = M0;
        int i = svb.L5;
        alertDialog$Builder.l(2131624119, 72, svb.x0(null, i, false), null);
        alertDialog$Builder.m(i, null);
        alertDialog$Builder.j(fg6.M0(2131746975, null), new eh(context, (byte) 0));
        alertDialog$Builder.g(fg6.M0(2131751730, null), null);
        return wdVar;
    }

    public static void j0(String str, e eVar) {
        String G;
        if (str != null && str.startsWith("FLOOD_WAIT") && eVar != null && eVar.getParentActivity() != null) {
            int intValue = Utilities.z(str).intValue();
            if (intValue < 60) {
                G = fg6.G(intValue, "Seconds", new Object[0]);
            } else {
                G = fg6.G(intValue / 60, "Minutes", new Object[0]);
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
            String M0 = fg6.M0(2131689472, null);
            wd wdVar = alertDialog$Builder.a;
            wdVar.S = M0;
            wdVar.U = fg6.a0("FloodWaitTime", null, 2131750639, G);
            alertDialog$Builder.j(fg6.M0(2131747506, null), null);
            eVar.showDialog(wdVar, true, null);
        }
    }

    public static void k(Context context, nvb nvbVar, vj vjVar) {
        int x0;
        int x02;
        int x03;
        int x04;
        int x05;
        if (context == null) {
            return;
        }
        int i = svb.j5;
        if (nvbVar != null) {
            x0 = nvbVar.g(i);
            x02 = nvbVar.g(svb.h5);
            nvbVar.g(svb.yj);
            nvbVar.g(svb.Cj);
            nvbVar.g(svb.E8);
            nvbVar.g(svb.G8);
            nvbVar.g(svb.i6);
            x03 = nvbVar.g(svb.Hi);
            x04 = nvbVar.g(svb.Di);
            x05 = nvbVar.g(svb.Fi);
        } else {
            x0 = svb.x0(null, i, false);
            x02 = svb.x0(null, svb.h5, false);
            svb.x0(null, svb.yj, false);
            svb.x0(null, svb.Cj, false);
            svb.x0(null, svb.E8, false);
            svb.x0(null, svb.G8, false);
            svb.x0(null, svb.i6, false);
            x03 = svb.x0(null, svb.Hi, false);
            x04 = svb.x0(null, svb.Di, false);
            x05 = svb.x0(null, svb.Fi, false);
        }
        int i2 = x04;
        int i3 = x05;
        int i4 = x02;
        int i5 = x03;
        in6 in6Var = new in6(context, nvbVar);
        ((qy0) in6Var.a).u0 = false;
        int[] iArr = {0, 1440, 2880, 4320, 5760, 7200, 8640, 10080, 20160, 30240, 44640, 89280, 133920, 178560, 223200, 267840, 525600};
        ej ejVar = new ej(context, nvbVar, iArr);
        ejVar.setMinValue(0);
        ejVar.setMaxValue(16);
        ejVar.setTextColor(x0);
        ejVar.setValue(0);
        ejVar.setFormatter(new dh(iArr, (byte) 0));
        fj fjVar = new fj(context, ejVar, (byte) 0);
        fjVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        fjVar.addView(frameLayout, n0f.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(fg6.M0(2131753862, null));
        textView.setTextColor(x0);
        gu2.s(textView, 1, 20.0f);
        frameLayout.addView(textView, n0f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new r8((byte) 9));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        fjVar.addView(linearLayout, n0f.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        gj gjVar = new gj(context, true, true, false, (byte) 0);
        linearLayout.addView(ejVar, n0f.l(1.0f, 0, 270));
        gjVar.setPadding(0, 0, 0, 0);
        gjVar.setGravity(17);
        gjVar.setTextColor(i5);
        gjVar.setTextSize(ul.M(14.0f));
        gjVar.setTypeface(ul.o());
        int M = ul.M(8.0f);
        gjVar.setBackgroundDrawable(svb.i0(M, M, M, M, i2, i3, i3));
        fjVar.addView(gjVar, n0f.t(-1, 48, 83, 16, 15, 16, 16));
        gjVar.setText(fg6.M0(2131751392, null));
        ejVar.setOnValueChangedListener(new m0(gjVar, (byte) 14));
        gjVar.setOnClickListener(new qg(iArr, ejVar, vjVar, in6Var, (byte) 1));
        qy0 qy0Var = (qy0) in6Var.a;
        qy0Var.N = fjVar;
        qy0Var.show();
        qy0Var.o0(i4);
        qy0Var.G(i4);
    }

    public static void k0(Context context, nvb nvbVar, int i, TL_stars.StarGift starGift, long j, Runnable runnable) {
        TLObject b2 = qh7.s1(i).b2(j);
        LinearLayout j2 = to9.j(context, 1);
        j2.addView(new m1b(context, starGift, b2), n0f.t(-1, -2, 48, 0, -4, 0, 0));
        TextView textView = new TextView(context);
        qwb.X(textView, svb.j5, nvbVar);
        textView.setTextSize(1, 16.0f);
        to9.r(null, null, 2131749358, new Object[]{ai3.G(null, null, b2)}, textView);
        j2.addView(textView, n0f.t(-1, -2, 48, 24, 0, 24, 4));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nvbVar, context);
        alertDialog$Builder.n(j2);
        alertDialog$Builder.j(fg6.M0(2131749359, null), new he(runnable, (byte) 1));
        alertDialog$Builder.g(fg6.M0(2131752563, null), null);
        alertDialog$Builder.o();
    }

    public static in6 l(Context context, String str, String str2, TL_account.TL_birthday tL_birthday, mkc mkcVar, Runnable runnable, boolean z, boolean z2, nvb nvbVar) {
        int i;
        int i2;
        if (context == null) {
            return null;
        }
        in6 in6Var = new in6(context, nvbVar);
        ((qy0) in6Var.a).u0 = false;
        ww7 ww7Var = new ww7(context, nvbVar);
        ww7Var.setTextOffset(ul.M(10.0f));
        ww7Var.setItemCount(5);
        ww7 ww7Var2 = new ww7(context, nvbVar);
        ww7Var2.setItemCount(5);
        ww7Var2.setTextOffset(-ul.M(10.0f));
        ww7 ww7Var3 = new ww7(context, nvbVar);
        ww7Var3.setItemCount(5);
        ww7Var3.setTextOffset(-ul.M(24.0f));
        wi wiVar = new wi(context, ww7Var, ww7Var2, ww7Var3);
        wiVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        wiVar.addView(frameLayout, n0f.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(str);
        xg4.w(textView, svb.j5, nvbVar, 1, 20.0f);
        frameLayout.addView(textView, n0f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new r8((byte) 1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setGravity(17);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        wiVar.addView(linearLayout, n0f.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        Calendar calendar = Calendar.getInstance();
        int i3 = calendar.get(1) - 149;
        calendar.setTimeInMillis(System.currentTimeMillis());
        int i4 = calendar.get(5);
        int i5 = calendar.get(2);
        int i6 = calendar.get(1);
        int i7 = i6 + 1;
        le leVar = new le(ww7Var3, i7, ww7Var, ww7Var2, i6, i5, i4);
        System.currentTimeMillis();
        TextView textView2 = new TextView(context);
        linearLayout.addView(ww7Var, n0f.l(0.25f, 0, 270));
        ww7Var.setMinValue(1);
        ww7Var.setMaxValue(31);
        ww7Var.setWrapSelectorWheel(false);
        ww7Var.setFormatter(new e((byte) 16));
        m0 m0Var = new m0(leVar, (byte) 8);
        ww7Var.setOnScrollListener(m0Var);
        ww7Var2.setMinValue(0);
        ww7Var2.setMaxValue(11);
        ww7Var2.setWrapSelectorWheel(false);
        linearLayout.addView(ww7Var2, n0f.l(0.5f, 0, 270));
        ww7Var2.setFormatter(new e((byte) 17));
        ww7Var2.setOnScrollListener(m0Var);
        ww7Var3.setMinValue(i3);
        ww7Var3.setMaxValue(i7);
        ww7Var3.setWrapSelectorWheel(false);
        ww7Var3.setFormatter(new me(i7, (byte) 0));
        linearLayout.addView(ww7Var3, n0f.l(0.25f, 0, 270));
        ww7Var3.setOnScrollListener(m0Var);
        if (tL_birthday != null) {
            ww7Var.setValue(tL_birthday.day);
            ww7Var2.setValue(tL_birthday.month - 1);
            if ((tL_birthday.flags & 1) != 0) {
                ww7Var3.setValue(tL_birthday.year);
            } else {
                ww7Var3.setValue(i7);
            }
        } else {
            ww7Var.setValue(calendar.get(5));
            ww7Var2.setValue(calendar.get(2));
            ww7Var3.setValue(i7);
        }
        leVar.run();
        if (runnable != null) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            db6 db6Var = new db6(context, null);
            db6Var.setPadding(ul.M(8.0f), 0, ul.M(8.0f), 0);
            db6Var.setTextSize(1, 13.0f);
            qwb.X(db6Var, svb.q5, nvbVar);
            qwb.G(db6Var, svb.Xc, nvbVar);
            db6Var.setGravity(17);
            frameLayout2.addView(db6Var, n0f.e(-2, -2, 17));
            wiVar.addView(frameLayout2, n0f.o(-1, -2));
            int i8 = uic.t0;
            ne neVar = new ne(i8, db6Var, (byte) 0);
            neVar.run();
            yt7.f(i8).h(frameLayout2, yt7.m0, new og2(neVar, (byte) 3));
            nx2.r(i8).D(false);
        }
        if (z) {
            g61 g61Var = new g61(nvbVar, context, false);
            g61Var.i(fg6.M0(2131751628, null), false, true);
            g61Var.setOnClickListener(new oe(ww7Var3, i7, leVar, (byte) 0));
            wiVar.addView(g61Var, n0f.t(-1, 48, 83, 16, 15, 16, 4));
        }
        textView2.setPadding(ul.M(34.0f), 0, ul.M(34.0f), 0);
        textView2.setGravity(17);
        qwb.X(textView2, svb.Hi, nvbVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(ul.o());
        textView2.setText(str2);
        int M = ul.M(24.0f);
        int i9 = svb.Di;
        int w0 = svb.w0(i9, nvbVar);
        int i10 = svb.Fi;
        int w02 = svb.w0(i10, nvbVar);
        kg0 i0 = svb.i0(M, M, M, M, w0, w02, w02);
        mwb M2 = qwb.M(i9);
        mwb M3 = qwb.M(i10);
        textView2.setBackground(i0);
        qwb.j(textView2, i0, M2, M3, nvbVar);
        b7f.b(textView2, 0.02f, 1.2f);
        if (z) {
            i = 0;
        } else {
            i = 15;
        }
        if (z2) {
            i2 = 0;
        } else {
            i2 = 16;
        }
        wiVar.addView(textView2, n0f.t(-1, 48, 83, 16, i, 16, i2));
        textView2.setOnClickListener(new pe(ww7Var, ww7Var2, ww7Var3, i7, in6Var, mkcVar));
        if (z2) {
            g61 g61Var2 = new g61(nvbVar, context, false);
            g61Var2.i(fg6.M0(2131753700, null), false, true);
            g61Var2.f();
            g61Var2.setOnClickListener(new t(in6Var, mkcVar, (byte) 12));
            wiVar.addView(g61Var2, n0f.t(-1, 48, 83, 16, 4, 16, 16));
        }
        ((qy0) in6Var.a).N = wiVar;
        return in6Var;
    }

    public static void l0(Context context, nvb nvbVar, String str, boolean z, final fkc fkcVar) {
        int i;
        if (!ul.E1(context)) {
            return;
        }
        final wd[] wdVarArr = new wd[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nvbVar, context);
        String M0 = fg6.M0(2131747454, null);
        wd wdVar = alertDialog$Builder.a;
        wdVar.S = M0;
        TextView textView = new TextView(context);
        textView.setText(str);
        textView.setTextSize(1, 14.0f);
        int i2 = svb.j5;
        qwb.X(textView, i2, nvbVar);
        textView.setGravity(17);
        textView.setMaxLines(5);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setPadding(ul.M(14.0f), ul.M(12.0f), ul.M(14.0f), ul.M(12.0f));
        ShapeDrawable b0 = svb.b0(ul.M(22.0f), svb.r1(0.06f, svb.w0(i2, nvbVar)));
        mwb K = qwb.K(0.06f, i2);
        textView.setBackground(b0);
        qwb.j(textView, b0, K, null, nvbVar);
        final ni2 ni2Var = new ni2(1, nvbVar, context);
        ni2Var.setMultiline(true);
        ni2Var.getTextView().getLayoutParams().width = -1;
        ni2Var.getTextView().setSingleLine(false);
        ni2Var.getTextView().setMaxLines(3);
        ni2Var.getTextView().setTextSize(1, 16.0f);
        if (z) {
            i = 2131752851;
        } else {
            i = 2131752850;
        }
        ni2Var.e(fg6.M0(i, null), "", false, false, false);
        ni2Var.setOnClickListener(new ee(ni2Var, (byte) 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.addView(textView, n0f.k(22.0f, 4.0f, 22.0f, 9.0f, -1, -2));
        linearLayout.addView(ni2Var, n0f.t(-1, -2, 3, 8, 6, 8, 4));
        alertDialog$Builder.n(linearLayout);
        wdVar.a = Math.min(ul.M(320.0f), (ul.q.x * 85) / 100);
        alertDialog$Builder.j(fg6.M0(2131747492, null), new td() {
            @Override
            public final void r(wd wdVar2, int i3) {
                byte b = r4;
                wd[] wdVarArr2 = wdVarArr;
                ni2 ni2Var2 = ni2Var;
                fkc fkcVar2 = fkcVar;
                switch (b) {
                    case 0:
                        fkcVar2.a(Boolean.TRUE, Boolean.valueOf(ni2Var2.b()));
                        wd wdVar3 = wdVarArr2[0];
                        if (wdVar3 != null) {
                            wdVar3.dismiss();
                            return;
                        }
                        return;
                    default:
                        fkcVar2.a(Boolean.FALSE, Boolean.valueOf(ni2Var2.b()));
                        wd wdVar4 = wdVarArr2[0];
                        if (wdVar4 != null) {
                            wdVar4.dismiss();
                            return;
                        }
                        return;
                }
            }
        });
        alertDialog$Builder.g(fg6.M0(2131752563, null), new td() {
            @Override
            public final void r(wd wdVar2, int i3) {
                byte b = r4;
                wd[] wdVarArr2 = wdVarArr;
                ni2 ni2Var2 = ni2Var;
                fkc fkcVar2 = fkcVar;
                switch (b) {
                    case 0:
                        fkcVar2.a(Boolean.TRUE, Boolean.valueOf(ni2Var2.b()));
                        wd wdVar3 = wdVarArr2[0];
                        if (wdVar3 != null) {
                            wdVar3.dismiss();
                            return;
                        }
                        return;
                    default:
                        fkcVar2.a(Boolean.FALSE, Boolean.valueOf(ni2Var2.b()));
                        wd wdVar4 = wdVarArr2[0];
                        if (wdVar4 != null) {
                            wdVar4.dismiss();
                            return;
                        }
                        return;
                }
            }
        });
        wdVarArr[0] = alertDialog$Builder.o();
    }

    public static void m(org.telegram.ui.ActionBar.e r30, java.util.concurrent.atomic.AtomicBoolean r31, org.telegram.tgnet.TLRPC.User r32, java.lang.Runnable r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xj.m(org.telegram.ui.ActionBar.e, java.util.concurrent.atomic.AtomicBoolean, org.telegram.tgnet.TLRPC$User, java.lang.Runnable):void");
    }

    public static void m0(Context context, String str, boolean z, boolean z2, boolean z3, boolean z4, long j, p11 p11Var, TLRPC.WebPage webPage, nvb nvbVar) {
        String scheme;
        boolean z5;
        boolean z6;
        if (!ul.E1(context)) {
            return;
        }
        if (str == null) {
            scheme = null;
        } else {
            scheme = Uri.parse(str).getScheme();
        }
        if (!q11.h(str) && z3 && !"mailto".equalsIgnoreCase(scheme)) {
            String d = q11.d(str, z);
            mg2 mg2Var = new mg2(context, str, j, z2, p11Var);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nvbVar, context);
            String M0 = fg6.M0(2131747454, null);
            wd wdVar = alertDialog$Builder.a;
            wdVar.S = M0;
            TextView textView = new TextView(context);
            textView.setText(d);
            textView.setTextSize(1, 14.0f);
            int i = svb.j5;
            qwb.X(textView, i, nvbVar);
            textView.setGravity(17);
            textView.setMaxLines(5);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setPadding(ul.M(14.0f), ul.M(12.0f), ul.M(14.0f), ul.M(12.0f));
            ShapeDrawable b0 = svb.b0(ul.M(22.0f), svb.r1(0.06f, svb.w0(i, nvbVar)));
            mwb K = qwb.K(0.06f, i);
            textView.setBackground(b0);
            qwb.j(textView, b0, K, null, nvbVar);
            LinearLayout j2 = to9.j(context, 1);
            j2.addView(textView, n0f.k(22.0f, 4.0f, 22.0f, 9.0f, -1, -2));
            int i2 = m6d.f;
            if (webPage != null && (webPage.site_name != null || webPage.title != null || webPage.description != null || webPage.photo != null || webPage.document != null)) {
                m6d m6dVar = new m6d(context, nvbVar);
                m6dVar.setWebPage(webPage);
                j2.addView(m6dVar, n0f.k(22.0f, 3.0f, 22.0f, 7.0f, -1, -2));
            }
            alertDialog$Builder.n(j2);
            wdVar.a = Math.min(ul.M(320.0f), (ul.q.x * 85) / 100);
            alertDialog$Builder.j(fg6.M0(2131747492, null), new m0(mg2Var, (byte) 15));
            alertDialog$Builder.g(fg6.M0(2131752563, null), null);
            alertDialog$Builder.o();
            return;
        }
        Uri parse = Uri.parse(str);
        if (j == 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (z4 && Uri.parse(str).getPath().matches("^/\\w*/[^\\d]*(?:\\?startapp=.*?|)$")) {
            z6 = true;
        } else {
            z6 = false;
        }
        q11.t(context, parse, z5, z2, z6, p11Var, null, false, true, false, false);
    }

    public static void n(e eVar, TLRPC.User user, Runnable runnable, Runnable runnable2) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        ?? r5;
        Context context = eVar.getContext();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
        db6 db6Var = new db6(context, null);
        yt7.i(db6Var);
        qwb.X(db6Var, svb.j5, null);
        qwb.G(db6Var, svb.Xc, null);
        db6Var.setTextSize(1, 16.0f);
        if (fg6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        db6Var.setGravity(i | 48);
        FrameLayout frameLayout = new FrameLayout(context);
        wd wdVar = alertDialog$Builder.a;
        wdVar.H = (byte) 6;
        alertDialog$Builder.n(frameLayout);
        uc0 uc0Var = new uc0((nvb) null);
        uc0Var.s(ul.M(18.0f));
        gf0 gf0Var = new gf0(context);
        gf0Var.setRoundRadius(ul.M(20.0f));
        if (fg6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        frameLayout.addView(gf0Var, n0f.d(40, 40.0f, i2 | 48, 22.0f, 5.0f, 22.0f, 0.0f));
        tta ttaVar = new tta(context);
        qwb.W(ttaVar, svb.E8, null);
        ttaVar.setTextSize(20);
        ttaVar.setTypeface(ul.o());
        if (fg6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        ttaVar.setGravity(i3 | 16);
        ttaVar.setEllipsizeByGradient(true);
        ttaVar.l(user.first_name, false);
        if (user.scam) {
            ttaVar.i(svb.f1);
        } else if (user.fake) {
            ttaVar.i(svb.g1);
        } else if (user.verified) {
            Drawable e = f10.e(context, 2131232823);
            int i11 = svb.z9;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            qwb.x(ttaVar, e, i11, null, mode);
            Drawable e2 = f10.e(context, 2131232824);
            qwb.x(ttaVar, e2, svb.A9, null, mode);
            ttaVar.i(new uo2(e, e2));
        }
        TextView textView = new TextView(context);
        qwb.X(textView, svb.m5, null);
        er8.w(textView, 1, 14.0f, 1, 1);
        textView.setSingleLine(true);
        if (fg6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        textView.setGravity(i4 | 16);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setOnClickListener(new ge(user, eVar, alertDialog$Builder, (byte) 0));
        SpannableString valueOf = SpannableString.valueOf(fg6.M0(2131748079, null).concat("  "));
        ro2 ro2Var = new ro2(2131230878, 0);
        ro2Var.n = 1;
        ro2Var.c(ul.M(10.0f));
        valueOf.setSpan(ro2Var, valueOf.length() - 1, valueOf.length(), 33);
        textView.setText(valueOf);
        boolean z = fg6.a0;
        if (z) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        int i12 = i5 | 48;
        int i13 = 76;
        if (z) {
            i6 = 21;
        } else {
            i6 = 76;
        }
        float f = i6;
        if (z) {
            i7 = 76;
        } else {
            i7 = 21;
        }
        frameLayout.addView(ttaVar, n0f.d(-1, -2.0f, i12, f, 0.0f, i7, 0.0f));
        boolean z2 = fg6.a0;
        if (z2) {
            i8 = 5;
        } else {
            i8 = 3;
        }
        int i14 = i8 | 48;
        if (z2) {
            i9 = 21;
        } else {
            i9 = 76;
        }
        float f2 = i9;
        if (!z2) {
            i13 = 21;
        }
        frameLayout.addView(textView, n0f.d(-1, -2.0f, i14, f2, 24.0f, i13, 0.0f));
        if (fg6.a0) {
            i10 = 5;
        } else {
            i10 = 3;
        }
        frameLayout.addView(db6Var, n0f.d(-2, -2.0f, i10 | 48, 24.0f, 57.0f, 24.0f, 1.0f));
        if (ijc.B(user)) {
            uc0Var.p = 0.8f;
            uc0Var.f(12);
            r5 = 0;
            gf0Var.n(null, null, uc0Var, user);
        } else {
            r5 = 0;
            uc0Var.p = 1.0f;
            eVar.getCurrentAccount();
            uc0Var.q(user);
            gf0Var.g(user, uc0Var);
        }
        alertDialog$Builder.j(fg6.M0(2131744514, r5), new he(runnable, (byte) 0));
        alertDialog$Builder.g(fg6.M0(2131752563, r5), r5);
        eVar.showDialog(wdVar, false, new ie(runnable2, (byte) 0));
        db6Var.setText(ul.P2(fg6.M0(2131752870, r5), -1, 0, new je(wdVar, context, (byte) 0), r5));
    }

    public static void n0(e eVar, String str, boolean z, boolean z2) {
        o0(eVar, str, z, true, z2, false, null, null, null);
    }

    public static in6 o(Activity activity, zj7 zj7Var, nvb nvbVar) {
        if (activity == null) {
            return null;
        }
        in6 in6Var = new in6(activity, nvbVar);
        ((qy0) in6Var.a).u0 = false;
        ww7 ww7Var = new ww7(activity, nvbVar);
        ww7Var.setTextOffset(ul.M(10.0f));
        ww7Var.setItemCount(5);
        ww7 ww7Var2 = new ww7(activity, nvbVar);
        ww7Var2.setItemCount(5);
        ww7Var2.setTextOffset(-ul.M(10.0f));
        ww7 ww7Var3 = new ww7(activity, nvbVar);
        ww7Var3.setItemCount(5);
        ww7Var3.setTextOffset(-ul.M(24.0f));
        oi oiVar = new oi(activity, ww7Var, ww7Var2, ww7Var3, (byte) 6);
        oiVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(activity);
        oiVar.addView(frameLayout, n0f.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(activity);
        textView.setText(fg6.M0(2131752090, null));
        xg4.w(textView, svb.j5, nvbVar, 1, 20.0f);
        frameLayout.addView(textView, n0f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new r8((byte) 10));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        oiVar.addView(linearLayout, n0f.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        System.currentTimeMillis();
        zb zbVar = new zb(activity, (byte) 7);
        linearLayout.addView(ww7Var, n0f.l(0.25f, 0, 270));
        ww7Var.setMinValue(1);
        ww7Var.setMaxValue(31);
        ww7Var.setWrapSelectorWheel(false);
        ww7Var.setFormatter(new pg((byte) 11));
        fg fgVar = new fg(ww7Var, ww7Var2, ww7Var3, (byte) 2);
        ww7Var.setOnValueChangedListener(fgVar);
        ww7Var2.setMinValue(0);
        ww7Var2.setMaxValue(11);
        ww7Var2.setWrapSelectorWheel(false);
        linearLayout.addView(ww7Var2, n0f.l(0.5f, 0, 270));
        ww7Var2.setFormatter(new pg((byte) 12));
        ww7Var2.setOnValueChangedListener(fgVar);
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(1375315200000L);
        int i = calendar.get(1);
        calendar.setTimeInMillis(System.currentTimeMillis());
        int i2 = calendar.get(1);
        ww7Var3.setMinValue(i);
        ww7Var3.setMaxValue(i2);
        ww7Var3.setWrapSelectorWheel(false);
        ww7Var3.setFormatter(new pg((byte) 13));
        linearLayout.addView(ww7Var3, n0f.l(0.25f, 0, 270));
        ww7Var3.setOnValueChangedListener(fgVar);
        ww7Var.setValue(31);
        ww7Var2.setValue(12);
        ww7Var3.setValue(i2);
        b(ww7Var, ww7Var2, ww7Var3);
        zbVar.setPadding(ul.M(34.0f), 0, ul.M(34.0f), 0);
        zbVar.setGravity(17);
        qwb.X(zbVar, svb.Hi, nvbVar);
        zbVar.setTextSize(1, 14.0f);
        zbVar.setTypeface(ul.o());
        zbVar.setText(fg6.M0(2131748812, null));
        int M = ul.M(8.0f);
        int i3 = svb.Di;
        int w0 = svb.w0(i3, nvbVar);
        int i4 = svb.Fi;
        int w02 = svb.w0(i4, nvbVar);
        kg0 i0 = svb.i0(M, M, M, M, w0, w02, w02);
        mwb M2 = qwb.M(i3);
        mwb M3 = qwb.M(i4);
        zbVar.setBackground(i0);
        qwb.j(zbVar, i0, M2, M3, nvbVar);
        oiVar.addView(zbVar, n0f.t(-1, 48, 83, 16, 15, 16, 16));
        zbVar.setOnClickListener(new lg(ww7Var, ww7Var2, ww7Var3, calendar, zj7Var, in6Var, (byte) 2));
        ((qy0) in6Var.a).N = oiVar;
        return in6Var;
    }

    public static void o0(e eVar, String str, boolean z, boolean z2, boolean z3, boolean z4, p11 p11Var, TLRPC.WebPage webPage, nvb nvbVar) {
        long j;
        if (eVar != null && eVar.getParentActivity() != null) {
            if (eVar instanceof gw1) {
                j = ((gw1) eVar).y8;
            } else {
                j = 0;
            }
            m0(eVar.getParentActivity(), str, z, z2, z3, z4, j, p11Var, webPage, nvbVar);
        }
    }

    public static void p(e eVar, TLRPC.User user, boolean z) {
        String M0;
        String a0;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        if (eVar.getParentActivity() != null && user != null && !ijc.z(user) && uic.h(eVar.getCurrentAccount()).e() != user.id) {
            eVar.getCurrentAccount();
            Activity parentActivity = eVar.getParentActivity();
            FrameLayout frameLayout = new FrameLayout(parentActivity);
            if (z) {
                M0 = fg6.M0(2131743206, null);
                a0 = fg6.a0("VideoCallAlert", null, 2131743207, ijc.r(user));
            } else {
                M0 = fg6.M0(2131752605, null);
                a0 = fg6.a0("CallAlert", null, 2131752606, ijc.r(user));
            }
            TextView textView = new TextView(parentActivity);
            yt7.i(textView);
            qwb.X(textView, svb.j5, null);
            textView.setTextSize(1, 16.0f);
            int i6 = 3;
            if (fg6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            textView.setGravity(i | 48);
            textView.setText(ul.U2(a0));
            uc0 uc0Var = new uc0((nvb) null);
            uc0Var.s(ul.M(12.0f));
            uc0Var.p = 1.0f;
            eVar.getCurrentAccount();
            uc0Var.q(user);
            gf0 gf0Var = new gf0(parentActivity);
            gf0Var.setRoundRadius(ul.M(20.0f));
            gf0Var.g(user, uc0Var);
            if (fg6.a0) {
                i2 = 5;
            } else {
                i2 = 3;
            }
            frameLayout.addView(gf0Var, n0f.d(40, 40.0f, i2 | 48, 22.0f, 5.0f, 22.0f, 0.0f));
            TextView textView2 = new TextView(parentActivity);
            xg4.w(textView2, svb.E8, null, 1, 20.0f);
            textView2.setLines(1);
            textView2.setMaxLines(1);
            textView2.setSingleLine(true);
            if (fg6.a0) {
                i3 = 5;
            } else {
                i3 = 3;
            }
            textView2.setGravity(i3 | 16);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setText(M0);
            boolean z2 = fg6.a0;
            if (z2) {
                i4 = 5;
            } else {
                i4 = 3;
            }
            int i7 = i4 | 48;
            int i8 = 76;
            if (z2) {
                i5 = 21;
            } else {
                i5 = 76;
            }
            float f = i5;
            if (!z2) {
                i8 = 21;
            }
            frameLayout.addView(textView2, n0f.d(-1, -2.0f, i7, f, 11.0f, i8, 0.0f));
            if (fg6.a0) {
                i6 = 5;
            }
            frameLayout.addView(textView, n0f.d(-2, -2.0f, i6 | 48, 24.0f, 57.0f, 24.0f, 9.0f));
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
            alertDialog$Builder.n(frameLayout);
            alertDialog$Builder.j(fg6.M0(2131752608, null), new ph(eVar, user, z, (byte) 0));
            alertDialog$Builder.g(fg6.M0(2131752563, null), null);
            eVar.showDialog(alertDialog$Builder.a);
        }
    }

    public static void p0(Activity activity, int i, Runnable runnable, boolean z, nvb nvbVar) {
        boolean z2;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i2 = qh7.s1(i).i3;
        if ((i2 & 1) != 0) {
            f10.s(null, 2131748430, arrayList, 0, arrayList2);
        }
        if ((i2 & 2) != 0) {
            f10.s(null, 2131748432, arrayList, 1, arrayList2);
        }
        if ((i2 & 4) != 0) {
            f10.s(null, 2131748428, arrayList, 3, arrayList2);
        }
        arrayList.add(fg6.M0(2131748431, null));
        arrayList2.add(2);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nvbVar, activity);
        alertDialog$Builder.a.S = fg6.M0(2131748429, null);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            l99 l99Var = new l99(activity, nvbVar);
            l99Var.setPadding(ul.M(4.0f), 0, ul.M(4.0f), 0);
            l99Var.setTag(Integer.valueOf(i3));
            a(l99Var, svb.g7, svb.E5, null);
            CharSequence charSequence = (CharSequence) arrayList.get(i3);
            if (fma.k0 == ((Integer) arrayList2.get(i3)).intValue()) {
                z2 = true;
            } else {
                z2 = false;
            }
            l99Var.b(charSequence, z2);
            int i4 = svb.i6;
            kg0 f0 = svb.f0(svb.x0(null, i4, false), 2, -1);
            mwb M = qwb.M(i4);
            l99Var.setBackground(f0);
            qwb.j(l99Var, f0, null, M, null);
            linearLayout.addView(l99Var);
            l99Var.setOnClickListener(new c0(arrayList2, runnable, alertDialog$Builder, (byte) 2));
        }
        if (!z) {
            alertDialog$Builder.g(fg6.M0(2131752563, null), null);
        }
        wd o = alertDialog$Builder.o();
        if (z) {
            o.setCanceledOnTouchOutside(false);
        }
    }

    public static void q(org.telegram.ui.ActionBar.e r32, int r33, org.telegram.tgnet.TLRPC.User r34, org.telegram.tgnet.TLRPC.Chat r35, boolean r36, defpackage.xj7 r37, defpackage.nvb r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xj.q(org.telegram.ui.ActionBar.e, int, org.telegram.tgnet.TLRPC$User, org.telegram.tgnet.TLRPC$Chat, boolean, xj7, nvb):void");
    }

    public static void q0(int i, nvb nvbVar, e eVar) {
        if (i != 0 && eVar != null && eVar.getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nvbVar, eVar.getParentActivity());
            String M0 = fg6.M0(2131743513, null);
            wd wdVar = alertDialog$Builder.a;
            wdVar.S = M0;
            if (i == 1) {
                wdVar.U = fg6.M0(2131751045, null);
            } else if (i == 2) {
                wdVar.U = fg6.M0(2131751057, null);
            } else if (i == 3) {
                wdVar.U = fg6.M0(2131751051, null);
            } else if (i == 4) {
                wdVar.U = fg6.M0(2131751044, null);
            } else if (i == 5) {
                wdVar.U = fg6.M0(2131751056, null);
            } else if (i == 6) {
                wdVar.U = fg6.M0(2131751050, null);
            } else if (i == 7) {
                wdVar.U = fg6.M0(2131751048, null);
            } else if (i == 8) {
                wdVar.U = fg6.M0(2131751049, null);
            } else if (i == 9) {
                wdVar.U = fg6.M0(2131751040, null);
            } else if (i == 10) {
                wdVar.U = fg6.M0(2131751052, null);
            } else if (i == 11) {
                wdVar.U = fg6.M0(2131751041, null);
            } else if (i == 12) {
                wdVar.U = fg6.M0(2131751053, null);
            } else if (i == 13) {
                wdVar.U = fg6.M0(2131751038, null);
            } else if (i == 14) {
                wdVar.U = fg6.M0(2131751039, null);
            } else if (i == 15) {
                wdVar.U = fg6.M0(2131751046, null);
            } else if (i == 16) {
                wdVar.U = fg6.M0(2131751047, null);
            } else if (i == 17) {
                wdVar.U = fg6.M0(2131751058, null);
            } else if (i == 18) {
                wdVar.U = fg6.M0(2131751059, null);
            } else if (i == 19) {
                wdVar.U = fg6.M0(2131751054, null);
            } else if (i == 20) {
                wdVar.U = fg6.M0(2131751055, null);
            } else if (i == 21) {
                wdVar.U = fg6.M0(2131751042, null);
            } else if (i == 22) {
                wdVar.U = fg6.M0(2131751043, null);
            }
            alertDialog$Builder.j(fg6.M0(2131747506, null), null);
            eVar.showDialog(wdVar, true, null);
        }
    }

    public static void r(e eVar, boolean z, TLRPC.Chat chat, TLRPC.User user, boolean z2, boolean z3, boolean z4, boolean z5, xj7 xj7Var) {
        nvb nvbVar;
        if (eVar != null) {
            nvbVar = eVar.getResourceProvider();
        } else {
            nvbVar = null;
        }
        s(eVar, z, false, chat, user, z2, z3, z4, z5, xj7Var, nvbVar);
    }

    public static wd r0(e eVar, String str, String str2, nvb nvbVar) {
        if (eVar == null) {
            eVar = LaunchActivity.S();
        }
        if (str2 != null && eVar != null && eVar.getParentActivity() != null) {
            wd wdVar = L(eVar.getParentActivity(), str, str2, null, null, nvbVar).a;
            eVar.showDialog(wdVar);
            return wdVar;
        }
        return null;
    }

    public static void s(final org.telegram.ui.ActionBar.e r44, final boolean r45, final boolean r46, final org.telegram.tgnet.TLRPC.Chat r47, final org.telegram.tgnet.TLRPC.User r48, final boolean r49, final boolean r50, boolean r51, final boolean r52, final defpackage.xj7 r53, final defpackage.nvb r54) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xj.s(org.telegram.ui.ActionBar.e, boolean, boolean, org.telegram.tgnet.TLRPC$Chat, org.telegram.tgnet.TLRPC$User, boolean, boolean, boolean, boolean, xj7, nvb):void");
    }

    public static wd s0(e eVar, String str, CharSequence charSequence, String str2, boolean z, Runnable runnable) {
        TextView textView;
        wd M = M(eVar.getContext(), eVar.getResourceProvider(), str, charSequence, str2, runnable);
        eVar.showDialog(M);
        if (z && (textView = (TextView) M.f(-1)) != null) {
            qwb.X(textView, svb.q7, null);
        }
        return M;
    }

    public static wd t(Activity activity, final long j, final long j2, final int i, final Runnable runnable, nvb nvbVar) {
        int i2;
        boolean z;
        SharedPreferences sharedPreferences = qh7.s1(uic.t0).Z3;
        final String p = xv7.p(j, j2, false);
        int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i3 != 0) {
            if (sharedPreferences.contains("color_" + p)) {
                i2 = ez6.g("color_", p, sharedPreferences, -16776961);
            } else if (ai3.y(j)) {
                i2 = sharedPreferences.getInt("GroupLed", -16776961);
            } else {
                i2 = sharedPreferences.getInt("MessagesLed", -16776961);
            }
        } else if (i == 1) {
            i2 = sharedPreferences.getInt("MessagesLed", -16776961);
        } else if (i == 0) {
            i2 = sharedPreferences.getInt("GroupLed", -16776961);
        } else if (i == 3) {
            i2 = sharedPreferences.getInt("StoriesLed", -16776961);
        } else if (i != 5 && i != 4) {
            i2 = sharedPreferences.getInt("ChannelLed", -16776961);
        } else {
            i2 = sharedPreferences.getInt("ReactionsLed", -16776961);
        }
        LinearLayout l = gu2.l(activity, 1);
        String[] strArr = {fg6.M0(2131751970, null), fg6.M0(2131751975, null), fg6.M0(2131751964, null), fg6.M0(2131751976, null), fg6.M0(2131751977, null), fg6.M0(2131751978, null), fg6.M0(2131751966, null), fg6.M0(2131751971, null), fg6.M0(2131751965, null)};
        final int[] iArr = {i2};
        for (int i4 = 0; i4 < 9; i4++) {
            l99 l99Var = new l99(activity, nvbVar);
            l99Var.setPadding(ul.M(4.0f), 0, ul.M(4.0f), 0);
            l99Var.setTag(Integer.valueOf(i4));
            int i5 = qsb.e[i4];
            l99Var.a(i5, i5);
            String str = strArr[i4];
            if (i2 == qsb.f[i4]) {
                z = true;
            } else {
                z = false;
            }
            l99Var.b(str, z);
            l.addView(l99Var);
            l99Var.setOnClickListener(new bg(l, iArr));
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nvbVar, activity);
        String M0 = fg6.M0(2131748733, null);
        wd wdVar = alertDialog$Builder.a;
        wdVar.S = M0;
        alertDialog$Builder.n(l);
        alertDialog$Builder.j(fg6.M0(2131745223, null), new td() {
            @Override
            public final void r(wd wdVar2, int i6) {
                SharedPreferences.Editor edit = qh7.s1(uic.t0).Z3.edit();
                long j3 = j;
                int i7 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                int[] iArr2 = iArr;
                if (i7 != 0) {
                    edit.putInt(f10.i("color_", p), iArr2[0]);
                    xv7.n(uic.t0).f(j3, j2);
                } else {
                    int i8 = i;
                    if (i8 == 1) {
                        edit.putInt("MessagesLed", iArr2[0]);
                    } else if (i8 == 0) {
                        edit.putInt("GroupLed", iArr2[0]);
                    } else if (i8 == 3) {
                        edit.putInt("StoriesLed", iArr2[0]);
                    } else if (i8 != 5 && i8 != 4) {
                        edit.putInt("ChannelLed", iArr2[0]);
                    } else {
                        edit.putInt("ReactionLed", iArr2[0]);
                    }
                    xv7.n(uic.t0).g(i8);
                }
                edit.commit();
                runnable.run();
            }
        });
        alertDialog$Builder.h(fg6.M0(2131748732, null), new zf(j, i, runnable, (byte) 1));
        if (i3 != 0) {
            alertDialog$Builder.g(fg6.M0(2131751558, null), new o(p, runnable, (byte) 5));
        }
        return wdVar;
    }

    public static void t0(String str, e eVar) {
        Context context;
        if (str == null) {
            return;
        }
        if (eVar != null && eVar.getParentActivity() != null) {
            context = eVar.getParentActivity();
        } else {
            context = a.b;
        }
        Toast.makeText(context, str, 1).show();
    }

    public static void u(e eVar, String str, String str2, String str3) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
        String M0 = fg6.M0(2131751746, null);
        wd wdVar = alertDialog$Builder.a;
        wdVar.S = M0;
        wdVar.U = fg6.a0("ContactNotRegistered", null, 2131751747, nx2.m(0, str, str2));
        alertDialog$Builder.g(fg6.M0(2131752563, null), null);
        alertDialog$Builder.j(fg6.M0(2131748921, null), new of((byte) 0, str3, eVar));
        eVar.showDialog(wdVar);
    }

    public static wd u0(Context context, String str, boolean z) {
        if (context == null || str == null) {
            return null;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
        String M0 = fg6.M0(2131689472, null);
        wd wdVar = alertDialog$Builder.a;
        wdVar.S = M0;
        wdVar.U = str;
        alertDialog$Builder.j(fg6.M0(2131747506, null), null);
        if (z) {
            alertDialog$Builder.g(fg6.M0(2131743418, null), new eh(context, (byte) 1));
        }
        return alertDialog$Builder.o();
    }

    public static AlertDialog$Builder v(Activity activity, final zj7 zj7Var) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        int i = svb.L5;
        alertDialog$Builder.l(2131624121, 72, svb.x0(null, i, false), null);
        alertDialog$Builder.m(i, null);
        alertDialog$Builder.a.U = ul.U2(fg6.M0(2131751732, null));
        alertDialog$Builder.j(fg6.M0(2131751731, null), new td() {
            @Override
            public final void r(wd wdVar, int i2) {
                byte b = r2;
                zj7 zj7Var2 = zj7Var;
                switch (b) {
                    case 0:
                        zj7Var2.a(1);
                        return;
                    default:
                        zj7Var2.a(0);
                        return;
                }
            }
        });
        alertDialog$Builder.g(fg6.M0(2131751730, null), new td() {
            @Override
            public final void r(wd wdVar, int i2) {
                byte b = r2;
                zj7 zj7Var2 = zj7Var;
                switch (b) {
                    case 0:
                        zj7Var2.a(1);
                        return;
                    default:
                        zj7Var2.a(0);
                        return;
                }
            }
        });
        return alertDialog$Builder;
    }

    public static void v0(ww7 ww7Var, ww7 ww7Var2, ww7 ww7Var3) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(2, ww7Var2.getValue());
        calendar.set(1, ww7Var3.getValue());
        ww7Var.setMinValue(1);
        ww7Var.setMaxValue(calendar.getActualMaximum(5));
    }

    public static AlertDialog$Builder w(Context context, int i, int i2, int i3, int i4, int i5, int i6, String str, final boolean z, qf qfVar) {
        if (context == null) {
            return null;
        }
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        final ww7 ww7Var = new ww7(context, null);
        final ww7 ww7Var2 = new ww7(context, null);
        final ww7 ww7Var3 = new ww7(context, null);
        linearLayout.addView(ww7Var2, n0f.l(0.3f, 0, -2));
        ww7Var2.setOnScrollListener(new tw7() {
            @Override
            public final void b(int i7) {
                byte b = r5;
                ww7 ww7Var4 = ww7Var3;
                ww7 ww7Var5 = ww7Var;
                ww7 ww7Var6 = ww7Var2;
                boolean z2 = z;
                switch (b) {
                    case 0:
                        if (z2 && i7 == 0) {
                            xj.d(ww7Var6, ww7Var5, ww7Var4);
                            return;
                        }
                        return;
                    case 1:
                        if (z2 && i7 == 0) {
                            xj.d(ww7Var6, ww7Var5, ww7Var4);
                            return;
                        }
                        return;
                    default:
                        if (z2 && i7 == 0) {
                            xj.d(ww7Var6, ww7Var5, ww7Var4);
                            return;
                        }
                        return;
                }
            }
        });
        ww7Var.setMinValue(0);
        ww7Var.setMaxValue(11);
        linearLayout.addView(ww7Var, n0f.l(0.3f, 0, -2));
        ww7Var.setFormatter(new e((byte) 22));
        ww7Var.setOnValueChangedListener(new fg(ww7Var2, ww7Var, ww7Var3, (byte) 0));
        ww7Var.setOnScrollListener(new tw7() {
            @Override
            public final void b(int i7) {
                byte b = r5;
                ww7 ww7Var4 = ww7Var3;
                ww7 ww7Var5 = ww7Var;
                ww7 ww7Var6 = ww7Var2;
                boolean z2 = z;
                switch (b) {
                    case 0:
                        if (z2 && i7 == 0) {
                            xj.d(ww7Var6, ww7Var5, ww7Var4);
                            return;
                        }
                        return;
                    case 1:
                        if (z2 && i7 == 0) {
                            xj.d(ww7Var6, ww7Var5, ww7Var4);
                            return;
                        }
                        return;
                    default:
                        if (z2 && i7 == 0) {
                            xj.d(ww7Var6, ww7Var5, ww7Var4);
                            return;
                        }
                        return;
                }
            }
        });
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(System.currentTimeMillis());
        int i7 = calendar.get(1);
        ww7Var3.setMinValue(i + i7);
        ww7Var3.setMaxValue(i2 + i7);
        ww7Var3.setValue(i7 + i3);
        linearLayout.addView(ww7Var3, n0f.l(0.4f, 0, -2));
        ww7Var3.setOnValueChangedListener(new fg(ww7Var2, ww7Var, ww7Var3, (byte) 1));
        ww7Var3.setOnScrollListener(new tw7() {
            @Override
            public final void b(int i72) {
                byte b = r5;
                ww7 ww7Var4 = ww7Var3;
                ww7 ww7Var5 = ww7Var;
                ww7 ww7Var6 = ww7Var2;
                boolean z2 = z;
                switch (b) {
                    case 0:
                        if (z2 && i72 == 0) {
                            xj.d(ww7Var6, ww7Var5, ww7Var4);
                            return;
                        }
                        return;
                    case 1:
                        if (z2 && i72 == 0) {
                            xj.d(ww7Var6, ww7Var5, ww7Var4);
                            return;
                        }
                        return;
                    default:
                        if (z2 && i72 == 0) {
                            xj.d(ww7Var6, ww7Var5, ww7Var4);
                            return;
                        }
                        return;
                }
            }
        });
        v0(ww7Var2, ww7Var, ww7Var3);
        if (z) {
            d(ww7Var2, ww7Var, ww7Var3);
        }
        if (i4 != -1) {
            ww7Var2.setValue(i4);
            ww7Var.setValue(i5);
            ww7Var3.setValue(i6);
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
        alertDialog$Builder.a.S = str;
        alertDialog$Builder.n(linearLayout);
        alertDialog$Builder.j(fg6.M0(2131745223, null), new gg(z, ww7Var2, ww7Var, ww7Var3, qfVar));
        alertDialog$Builder.g(fg6.M0(2131752563, null), null);
        return alertDialog$Builder;
    }

    public static void x(Context context, String str, String str2, long j, vj vjVar) {
        if (context == null) {
            return;
        }
        int x0 = svb.x0(null, svb.j5, false);
        int x02 = svb.x0(null, svb.h5, false);
        svb.x0(null, svb.yj, false);
        svb.x0(null, svb.Cj, false);
        svb.x0(null, svb.E8, false);
        svb.x0(null, svb.G8, false);
        svb.x0(null, svb.i6, false);
        int x03 = svb.x0(null, svb.Hi, false);
        int x04 = svb.x0(null, svb.Di, false);
        int x05 = svb.x0(null, svb.Fi, false);
        in6 in6Var = new in6(context, null);
        ((qy0) in6Var.a).u0 = false;
        ww7 ww7Var = new ww7(context, null);
        ww7Var.setTextColor(x0);
        ww7Var.setTextOffset(ul.M(10.0f));
        ww7Var.setItemCount(5);
        ww7 ww7Var2 = new ww7(context, null);
        ww7Var2.setItemCount(5);
        ww7Var2.setTextColor(x0);
        ww7Var2.setTextOffset(-ul.M(10.0f));
        ww7 ww7Var3 = new ww7(context, null);
        ww7Var3.setItemCount(5);
        ww7Var3.setTextColor(x0);
        ww7Var3.setTextOffset(-ul.M(34.0f));
        ww7 ww7Var4 = ww7Var;
        oi oiVar = new oi(context, ww7Var4, ww7Var2, ww7Var3, (byte) 2);
        oiVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        oiVar.addView(frameLayout, n0f.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(str);
        textView.setTextColor(x0);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(ul.o());
        frameLayout.addView(textView, n0f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new r8((byte) 4));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        oiVar.addView(linearLayout, n0f.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        Calendar calendar = Calendar.getInstance();
        zb zbVar = new zb(context, (byte) 2);
        linearLayout.addView(ww7Var4, n0f.l(0.5f, 0, 270));
        ww7Var4.setMinValue(0);
        ww7Var4.setMaxValue(365);
        ww7Var4.setWrapSelectorWheel(false);
        ww7Var4.setFormatter(new e((byte) 25));
        we weVar = new we(ww7Var4, ww7Var2, ww7Var3, (byte) 1);
        ww7Var4.setOnValueChangedListener(weVar);
        ww7Var2.setMinValue(0);
        ww7Var2.setMaxValue(23);
        linearLayout.addView(ww7Var2, n0f.l(0.2f, 0, 270));
        ww7Var2.setFormatter(new e((byte) 26));
        ww7Var2.setOnValueChangedListener(weVar);
        ww7Var3.setMinValue(0);
        ww7Var3.setMaxValue(59);
        ww7Var3.setValue(0);
        ww7Var3.setFormatter(new e((byte) 27));
        linearLayout.addView(ww7Var3, n0f.l(0.3f, 0, 270));
        ww7Var3.setOnValueChangedListener(weVar);
        if (j > 0 && j != 2147483646) {
            long j2 = j * 1000;
            calendar.setTimeInMillis(System.currentTimeMillis());
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            calendar.set(11, 0);
            int timeInMillis = (int) ((j2 - calendar.getTimeInMillis()) / 86400000);
            calendar.setTimeInMillis(j2);
            if (timeInMillis >= 0) {
                ww7Var3.setValue(calendar.get(12));
                ww7Var2.setValue(calendar.get(11));
                ww7Var4 = ww7Var4;
                ww7Var4.setValue(timeInMillis);
            } else {
                ww7Var4 = ww7Var4;
            }
        }
        g(null, null, 0L, 0L, 0, ww7Var4, ww7Var2, ww7Var3);
        zbVar.setPadding(ul.M(34.0f), 0, ul.M(34.0f), 0);
        zbVar.setGravity(17);
        zbVar.setTextColor(x03);
        zbVar.setTextSize(1, 14.0f);
        zbVar.setTypeface(ul.o());
        int M = ul.M(8.0f);
        zbVar.setBackgroundDrawable(svb.i0(M, M, M, M, x04, x05, x05));
        zbVar.setText(str2);
        oiVar.addView(zbVar, n0f.t(-1, 48, 83, 16, 15, 16, 16));
        zbVar.setOnClickListener(new lg(ww7Var4, ww7Var2, ww7Var3, calendar, vjVar, in6Var, (byte) 0));
        qy0 qy0Var = (qy0) in6Var.a;
        qy0Var.N = oiVar;
        qy0Var.show();
        qy0Var.o0(x02);
        qy0Var.G(x02);
    }

    public static void y(final org.telegram.ui.ActionBar.e r44, final org.telegram.tgnet.TLRPC.User r45, final org.telegram.tgnet.TLRPC.Chat r46, final org.telegram.tgnet.TLRPC.EncryptedChat r47, final org.telegram.tgnet.TLRPC.ChatFull r48, final long r49, final defpackage.k97 r51, final android.util.SparseArray[] r52, final defpackage.f97 r53, final int r54, final int r55, org.telegram.tgnet.TLRPC.ChannelParticipant[] r56, final java.lang.Runnable r57, final defpackage.nn1 r58, final defpackage.nvb r59) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xj.y(org.telegram.ui.ActionBar.e, org.telegram.tgnet.TLRPC$User, org.telegram.tgnet.TLRPC$Chat, org.telegram.tgnet.TLRPC$EncryptedChat, org.telegram.tgnet.TLRPC$ChatFull, long, k97, android.util.SparseArray[], f97, int, int, org.telegram.tgnet.TLRPC$ChannelParticipant[], java.lang.Runnable, nn1, nvb):void");
    }

    public static wd z(LaunchActivity launchActivity) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
        String M0 = fg6.M0(2131748461, null);
        wd wdVar = alertDialog$Builder.a;
        wdVar.S = M0;
        wdVar.U = fg6.M0(2131748462, null);
        alertDialog$Builder.g(fg6.M0(2131752563, null), null);
        alertDialog$Builder.j(fg6.M0(2131748464, null), new de(launchActivity, (byte) 2));
        return wdVar;
    }
}
