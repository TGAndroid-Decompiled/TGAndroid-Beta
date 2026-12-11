package defpackage;

import android.animation.AnimatorSet;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.media.Ringtone;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.provider.Settings;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.regex.Pattern;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.Switch;
public final class z29 extends e implements nu7 {
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public int V;
    public int W;
    public int X;
    public int Y;
    public int Z;
    public FrameLayout a;
    public int a0;
    public ye9 b;
    public boolean b0;
    public x29 c;
    public boolean c0;
    public AnimatorSet d;
    public final ewb e;
    public final long f;
    public final long h;
    public final boolean n;
    public boolean r;
    public y29 s;
    public aa2 w;
    public int x;
    public int y;

    public z29(Bundle bundle, ewb ewbVar) {
        super(bundle);
        this.e = ewbVar;
        this.f = bundle.getLong("dialog_id");
        this.h = bundle.getLong("topic_id");
        this.n = bundle.getBoolean("exception", false);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(jwb.U7));
        hashSet.add(Integer.valueOf(jwb.T7));
        hashSet.add(Integer.valueOf(jwb.S7));
        hashSet.add(Integer.valueOf(jwb.R7));
        hashSet.add(Integer.valueOf(jwb.Q7));
        hashSet.add(Integer.valueOf(jwb.P7));
        hashSet.add(Integer.valueOf(jwb.O7));
        hashSet.add(Integer.valueOf(jwb.J7));
        hashSet.add(Integer.valueOf(jwb.G6));
        hashSet.add(Integer.valueOf(jwb.z6));
        hashSet.add(Integer.valueOf(jwb.h7));
        hashSet.add(Integer.valueOf(jwb.g7));
        hashSet.add(Integer.valueOf(jwb.B6));
        hashSet.add(Integer.valueOf(jwb.I6));
        hashSet.add(Integer.valueOf(jwb.L6));
        hashSet.add(Integer.valueOf(jwb.d7));
        hashSet.add(Integer.valueOf(jwb.i6));
        hashSet.add(Integer.valueOf(jwb.t8));
        hashSet.add(Integer.valueOf(jwb.A8));
        hashSet.add(Integer.valueOf(jwb.s8));
        hashSet.add(Integer.valueOf(jwb.d6));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        long j = this.f;
        long j2 = this.h;
        String p = pw7.p(j, j2, false);
        this.simpleActionBar.setActionBarMenuOnItemClick(new v29(this, p));
        ewb ewbVar = this.e;
        aa2 aa2Var = new aa2(context, null, false, ewbVar);
        this.w = aa2Var;
        aa2Var.setOccupyStatusBar(!am.R1());
        if (j < 0) {
            if (j2 != 0) {
                TLRPC.TL_forumTopic f = getMessagesController().j4.f(-j, j2);
                zr4.q(this.w.getAvatarImageView(), f, false, true, ewbVar);
                this.simpleActionBar.setTitle(f.title);
            } else {
                TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-j));
                this.w.setChatAvatar(M0);
                this.simpleActionBar.setTitle(M0.title);
            }
        } else {
            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j));
            if (X1 != null) {
                this.w.setUserAvatar(X1);
                this.simpleActionBar.setTitle(px2.m(0, X1.first_name, X1.last_name));
            }
        }
        qta qtaVar = this.simpleActionBar;
        if (this.n) {
            qtaVar.setSubtitle(jh6.M0(2131747553, null));
            this.simpleActionBar.C(1, jh6.M0(2131745602, null), null, null);
        } else {
            qtaVar.setSubtitle(jh6.M0(2131751643, null));
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        ye9 ye9Var = new ye9(context, null);
        this.b = ye9Var;
        ye9Var.y1();
        this.b.setSectionsDrawBackground(true);
        frameLayout.addView(this.b, b1f.c(-1.0f, -1));
        ye9 ye9Var2 = this.b;
        x29 x29Var = new x29(this, context);
        this.c = x29Var;
        ye9Var2.setAdapter(x29Var);
        this.b.setItemAnimator(null);
        this.b.setLayoutAnimation(null);
        this.b.setLayoutManager(new xs((byte) 14));
        this.b.setOnItemClickListener(new hs((nu7) this, context, (Object) p, (byte) 3));
        this.a = frameLayout;
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ru7.h0) {
            try {
                this.c.f();
            } catch (Exception unused) {
            }
        }
    }

    @Override
    public final ye9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ewb getResourceProvider() {
        return this.e;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        ac2 ac2Var = new ac2(this, (byte) 7);
        arrayList.add(new jxb(this.b, 0, new Class[]{ftb.class}, new String[]{"checkBox"}, (Drawable[]) null, (ixb) null, jwb.M6));
        arrayList.add(new jxb(this.b, 0, new Class[]{ftb.class}, new String[]{"checkBox"}, (Drawable[]) null, (ixb) null, jwb.N6));
        arrayList.add(new jxb(this.b, 0, new Class[]{zic.class}, new String[]{"statusColor"}, (Drawable[]) null, ac2Var, jwb.y6));
        arrayList.add(new jxb(this.b, 0, new Class[]{zic.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, ac2Var, jwb.n6));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void n0(String str) {
        this.c0 = true;
        SharedPreferences.Editor edit = li7.s1(this.currentAccount).Z3.edit();
        SharedPreferences.Editor putBoolean = edit.putBoolean("custom_" + str, false);
        putBoolean.remove("notify2_" + str).apply();
        finishFragment();
        y29 y29Var = this.s;
        if (y29Var != null) {
            y29Var.e();
        }
    }

    public final void o0(int i, int i2, String str) {
        SharedPreferences.Editor edit = li7.s1(this.currentAccount).Z3.edit();
        SharedPreferences.Editor putInt = edit.putInt("smart_max_count_" + str, i);
        putInt.putInt("smart_delay_" + str, i2).apply();
        x29 x29Var = this.c;
        if (x29Var != null) {
            x29Var.g(this.J);
        }
    }

    @Override
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        int i3;
        Ringtone ringtone;
        if (i2 == -1 && intent != null) {
            Uri uri = (Uri) intent.getParcelableExtra("android.intent.extra.ringtone.PICKED_URI");
            String str = null;
            if (uri != null && (ringtone = RingtoneManager.getRingtone(a.b, uri)) != null) {
                if (i == 13) {
                    if (uri.equals(Settings.System.DEFAULT_RINGTONE_URI)) {
                        str = jh6.M0(2131751558, null);
                    } else {
                        str = ringtone.getTitle(getParentActivity());
                    }
                } else if (uri.equals(Settings.System.DEFAULT_NOTIFICATION_URI)) {
                    str = jh6.M0(2131744930, null);
                } else {
                    str = ringtone.getTitle(getParentActivity());
                }
                ringtone.stop();
            }
            SharedPreferences.Editor edit = li7.s1(this.currentAccount).Z3.edit();
            String p = pw7.p(this.f, this.h, false);
            if (i == 12) {
                if (str != null) {
                    edit.putString("sound_" + p, str);
                    edit.putString("sound_path_" + p, uri.toString());
                } else {
                    edit.putString("sound_" + p, "NoSound");
                    edit.putString("sound_path_" + p, "NoSound");
                }
                getNotificationsController().f(this.f, this.h);
            } else if (i == 13) {
                if (str != null) {
                    edit.putString("ringtone_" + p, str);
                    edit.putString("ringtone_path_" + p, uri.toString());
                } else {
                    edit.putString("ringtone_" + p, "NoSound");
                    edit.putString("ringtone_path_" + p, "NoSound");
                }
            }
            edit.apply();
            x29 x29Var = this.c;
            if (x29Var != null) {
                if (i == 13) {
                    i3 = this.S;
                } else {
                    i3 = this.H;
                }
                x29Var.g(i3);
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z29.onFragmentCreate():boolean");
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (!this.c0) {
            String p = pw7.p(this.f, this.h, false);
            SharedPreferences.Editor edit = li7.s1(this.currentAccount).Z3.edit();
            edit.putBoolean("custom_" + p, true).apply();
        }
        ru7.f(this.currentAccount).n(this, ru7.h0);
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        super.onInsets(i, i2, i3, i4);
        am.y3(this.w.e, 0, ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() - am.M(42.0f)) / 2) + this.mSystemInsets.b, am.M(6.0f), 0);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        am.E2(this.w.e);
        if (!this.n) {
            this.a.addView(this.w.e, b1f.e(42, 42, 53));
        }
        am.y3(this.w.e, 0, ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() - am.M(42.0f)) / 2) + this.mSystemInsets.b, am.M(6.0f), 0);
    }

    public final void p0(Context context, String str, View view, int i) {
        String str2;
        int x0;
        int x02;
        int x03;
        int x04;
        int x05;
        String str3;
        if (view.isEnabled()) {
            int i2 = this.Y;
            ewb ewbVar = this.e;
            Parcelable parcelable = null;
            if (i == i2) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ewbVar, context);
                String M0 = jh6.M0(2131745757, null);
                ce ceVar = alertDialog$Builder.a;
                ceVar.S = M0;
                ceVar.U = jh6.M0(2131745758, null);
                alertDialog$Builder.j(jh6.M0(2131745773, null), new t29(this, str));
                alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                showDialog(ceVar);
                TextView textView = (TextView) ceVar.d(-1);
                if (textView != null) {
                    hxb.X(textView, jwb.q7, null);
                }
            } else if (i == this.H) {
                Bundle bundle = new Bundle();
                bundle.putLong("dialog_id", this.f);
                bundle.putLong("topic_id", this.h);
                presentFragment(new hx7(bundle, ewbVar));
            } else if (i == this.S) {
                try {
                    Intent intent = new Intent("android.intent.action.RINGTONE_PICKER");
                    intent.putExtra("android.intent.extra.ringtone.TYPE", 1);
                    intent.putExtra("android.intent.extra.ringtone.SHOW_DEFAULT", true);
                    intent.putExtra("android.intent.extra.ringtone.SHOW_SILENT", true);
                    intent.putExtra("android.intent.extra.ringtone.DEFAULT_URI", RingtoneManager.getDefaultUri(1));
                    SharedPreferences sharedPreferences = li7.s1(this.currentAccount).Z3;
                    Uri uri = Settings.System.DEFAULT_NOTIFICATION_URI;
                    if (uri != null) {
                        str2 = uri.getPath();
                    } else {
                        str2 = null;
                    }
                    String string = sharedPreferences.getString("ringtone_path_" + str, str2);
                    if (string != null && !string.equals("NoSound")) {
                        parcelable = string.equals(str2) ? uri : Uri.parse(string);
                    }
                    intent.putExtra("android.intent.extra.ringtone.EXISTING_URI", parcelable);
                    startActivityForResult(intent, 13);
                } catch (Exception e) {
                    lf4.g(e, true);
                }
            } else if (i == this.I) {
                Activity parentActivity = getParentActivity();
                Runnable runnable = new Runnable(this) {
                    public final z29 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r2;
                        z29 z29Var = this.b;
                        switch (b) {
                            case 0:
                                x29 x29Var = z29Var.c;
                                if (x29Var != null) {
                                    x29Var.g(z29Var.I);
                                    return;
                                }
                                return;
                            case 1:
                                x29 x29Var2 = z29Var.c;
                                if (x29Var2 != null) {
                                    x29Var2.g(z29Var.T);
                                    return;
                                }
                                return;
                            case 2:
                                x29 x29Var3 = z29Var.c;
                                if (x29Var3 != null) {
                                    x29Var3.g(z29Var.K);
                                    return;
                                }
                                return;
                            default:
                                x29 x29Var4 = z29Var.c;
                                if (x29Var4 != null) {
                                    x29Var4.g(z29Var.W);
                                    return;
                                }
                                return;
                        }
                    }
                };
                Pattern pattern = ck.a;
                long j = this.f;
                if (j != 0) {
                    str3 = xz6.n(j, "vibrate_");
                } else {
                    str3 = "vibrate_messages";
                }
                showDialog(ck.V(parentActivity, j, this.h, str3, runnable, this.e));
            } else {
                int i3 = 2;
                if (i == this.F) {
                    ftb ftbVar = (ftb) view;
                    boolean z = !ftbVar.e.h;
                    this.r = z;
                    ftbVar.setChecked(z);
                    int childCount = this.b.getChildCount();
                    ArrayList arrayList = new ArrayList();
                    for (int i4 = 0; i4 < childCount; i4++) {
                        ie9 ie9Var = (ie9) this.b.U(this.b.getChildAt(i4));
                        int i5 = ie9Var.f;
                        View view2 = ie9Var.a;
                        int b = ie9Var.b();
                        if (b != this.F && b != this.Y) {
                            if (i5 != 0) {
                                if (i5 != 1) {
                                    if (i5 != 2) {
                                        if (i5 != 3) {
                                            if (i5 != 4) {
                                                if (i5 == 7 && b == this.G) {
                                                    ((ftb) view2).e(arrayList, this.r);
                                                }
                                            } else {
                                                ((ga9) view2).b(arrayList, this.r);
                                            }
                                        } else {
                                            ((htb) view2).a(arrayList, this.r);
                                        }
                                    } else {
                                        ((rtb) view2).c(arrayList, this.r);
                                    }
                                } else {
                                    ((avb) view2).a(arrayList, this.r);
                                }
                            } else {
                                ((yk5) view2).a(arrayList, this.r);
                            }
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        AnimatorSet animatorSet = this.d;
                        if (animatorSet != null) {
                            animatorSet.cancel();
                        }
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        this.d = animatorSet2;
                        animatorSet2.playTogether(arrayList);
                        this.d.addListener(new w29(this, (byte) 0));
                        this.d.setDuration(150L);
                        this.d.start();
                    }
                } else if (i == this.G) {
                    ftb ftbVar2 = (ftb) view;
                    Switch r3 = ftbVar2.e;
                    li7.s1(this.currentAccount).Z3.edit().putBoolean(j10.i("content_preview_", str), !r3.h).apply();
                    ftbVar2.setChecked(!r3.h);
                } else if (i == this.T) {
                    showDialog(ck.V(getParentActivity(), this.f, this.h, j10.i("calls_vibrate_", str), new Runnable(this) {
                        public final z29 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b2 = r2;
                            z29 z29Var = this.b;
                            switch (b2) {
                                case 0:
                                    x29 x29Var = z29Var.c;
                                    if (x29Var != null) {
                                        x29Var.g(z29Var.I);
                                        return;
                                    }
                                    return;
                                case 1:
                                    x29 x29Var2 = z29Var.c;
                                    if (x29Var2 != null) {
                                        x29Var2.g(z29Var.T);
                                        return;
                                    }
                                    return;
                                case 2:
                                    x29 x29Var3 = z29Var.c;
                                    if (x29Var3 != null) {
                                        x29Var3.g(z29Var.K);
                                        return;
                                    }
                                    return;
                                default:
                                    x29 x29Var4 = z29Var.c;
                                    if (x29Var4 != null) {
                                        x29Var4.g(z29Var.W);
                                        return;
                                    }
                                    return;
                            }
                        }
                    }, this.e));
                } else if (i == this.K) {
                    showDialog(ck.F(getParentActivity(), this.f, this.h, -1, new Runnable(this) {
                        public final z29 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b2 = r2;
                            z29 z29Var = this.b;
                            switch (b2) {
                                case 0:
                                    x29 x29Var = z29Var.c;
                                    if (x29Var != null) {
                                        x29Var.g(z29Var.I);
                                        return;
                                    }
                                    return;
                                case 1:
                                    x29 x29Var2 = z29Var.c;
                                    if (x29Var2 != null) {
                                        x29Var2.g(z29Var.T);
                                        return;
                                    }
                                    return;
                                case 2:
                                    x29 x29Var3 = z29Var.c;
                                    if (x29Var3 != null) {
                                        x29Var3.g(z29Var.K);
                                        return;
                                    }
                                    return;
                                default:
                                    x29 x29Var4 = z29Var.c;
                                    if (x29Var4 != null) {
                                        x29Var4.g(z29Var.W);
                                        return;
                                    }
                                    return;
                            }
                        }
                    }, this.e));
                } else if (i == this.J) {
                    if (getParentActivity() != null) {
                        SharedPreferences sharedPreferences2 = li7.s1(this.currentAccount).Z3;
                        int g = xz6.g("smart_max_count_", str, sharedPreferences2, 2);
                        int g2 = xz6.g("smart_delay_", str, sharedPreferences2, 180);
                        if (g != 0) {
                            i3 = g;
                        }
                        Activity parentActivity2 = getParentActivity();
                        t29 t29Var = new t29(this, str);
                        Pattern pattern2 = ck.a;
                        if (parentActivity2 != null) {
                            int i6 = jwb.j5;
                            if (ewbVar != null) {
                                x0 = ewbVar.g(i6);
                                x02 = ewbVar.g(jwb.h5);
                                ewbVar.g(jwb.yj);
                                ewbVar.g(jwb.Cj);
                                ewbVar.g(jwb.E8);
                                ewbVar.g(jwb.G8);
                                ewbVar.g(jwb.i6);
                                x03 = ewbVar.g(jwb.Hi);
                                x04 = ewbVar.g(jwb.Di);
                                x05 = ewbVar.g(jwb.Fi);
                            } else {
                                x0 = jwb.x0(null, i6, false);
                                x02 = jwb.x0(null, jwb.h5, false);
                                jwb.x0(null, jwb.yj, false);
                                jwb.x0(null, jwb.Cj, false);
                                jwb.x0(null, jwb.E8, false);
                                jwb.x0(null, jwb.G8, false);
                                jwb.x0(null, jwb.i6, false);
                                x03 = jwb.x0(null, jwb.Hi, false);
                                x04 = jwb.x0(null, jwb.Di, false);
                                x05 = jwb.x0(null, jwb.Fi, false);
                            }
                            int i7 = x04;
                            int i8 = x05;
                            xhd xhdVar = new xhd(parentActivity2, ewbVar);
                            ((vy0) xhdVar.a).u0 = false;
                            ox7 ox7Var = new ox7(parentActivity2, ewbVar);
                            ox7Var.setMinValue(0);
                            ox7Var.setMaxValue(10);
                            ox7Var.setTextColor(x0);
                            ox7Var.setValue(i3 - 1);
                            ox7Var.setWrapSelectorWheel(false);
                            ox7Var.setFormatter(new e((byte) 28));
                            ox7 ox7Var2 = new ox7(parentActivity2, ewbVar);
                            ox7Var2.setMinValue(0);
                            ox7Var2.setMaxValue(10);
                            ox7Var2.setTextColor(x0);
                            ox7Var2.setValue((g2 / 60) - 1);
                            ox7Var2.setWrapSelectorWheel(false);
                            ox7Var2.setFormatter(new e((byte) 29));
                            ox7 ox7Var3 = new ox7(parentActivity2, ewbVar);
                            ox7Var3.setMinValue(0);
                            ox7Var3.setMaxValue(0);
                            ox7Var3.setTextColor(x0);
                            ox7Var3.setValue(0);
                            ox7Var3.setWrapSelectorWheel(false);
                            ox7Var3.setFormatter(new ug((byte) 0));
                            ti tiVar = new ti(parentActivity2, ox7Var, ox7Var2, ox7Var3, (byte) 5);
                            tiVar.setOrientation(1);
                            FrameLayout frameLayout = new FrameLayout(parentActivity2);
                            tiVar.addView(frameLayout, b1f.t(-1, -2, 51, 22, 0, 0, 4));
                            TextView textView2 = new TextView(parentActivity2);
                            textView2.setText(jh6.M0(2131747779, null));
                            textView2.setTextColor(x0);
                            ku2.s(textView2, 1, 20.0f);
                            frameLayout.addView(textView2, b1f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                            textView2.setOnTouchListener(new r8((byte) 5));
                            LinearLayout linearLayout = new LinearLayout(parentActivity2);
                            linearLayout.setOrientation(0);
                            linearLayout.setWeightSum(1.0f);
                            tiVar.addView(linearLayout, b1f.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                            zb zbVar = new zb(parentActivity2, (byte) 5);
                            linearLayout.addView(ox7Var, b1f.l(0.4f, 0, 270));
                            linearLayout.addView(ox7Var3, b1f.p(0, -2, 0.2f, 16));
                            linearLayout.addView(ox7Var2, b1f.l(0.4f, 0, 270));
                            zbVar.setPadding(am.M(34.0f), 0, am.M(34.0f), 0);
                            zbVar.setGravity(17);
                            zbVar.setTextColor(x03);
                            zbVar.setTextSize(1, 14.0f);
                            zbVar.setTypeface(am.o());
                            int M = am.M(8.0f);
                            zbVar.setBackgroundDrawable(jwb.i0(M, M, M, M, i7, i8, i8));
                            zbVar.setText(jh6.M0(2131753852, null));
                            tiVar.addView(zbVar, b1f.t(-1, 48, 83, 16, 15, 16, 16));
                            ug ugVar = new ug((byte) 18);
                            ox7Var.setOnValueChangedListener(ugVar);
                            ox7Var2.setOnValueChangedListener(ugVar);
                            zbVar.setOnClickListener(new vg(ox7Var, ox7Var2, t29Var, xhdVar, (byte) 0));
                            vy0 vy0Var = (vy0) xhdVar.a;
                            vy0Var.N = tiVar;
                            vy0Var.show();
                            vy0Var.o0(x02);
                            vy0Var.G(x02);
                        }
                    }
                } else if (i == this.W) {
                    if (getParentActivity() != null) {
                        showDialog(ck.t(getParentActivity(), this.f, this.h, -1, new Runnable(this) {
                            public final z29 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                byte b2 = r2;
                                z29 z29Var = this.b;
                                switch (b2) {
                                    case 0:
                                        x29 x29Var = z29Var.c;
                                        if (x29Var != null) {
                                            x29Var.g(z29Var.I);
                                            return;
                                        }
                                        return;
                                    case 1:
                                        x29 x29Var2 = z29Var.c;
                                        if (x29Var2 != null) {
                                            x29Var2.g(z29Var.T);
                                            return;
                                        }
                                        return;
                                    case 2:
                                        x29 x29Var3 = z29Var.c;
                                        if (x29Var3 != null) {
                                            x29Var3.g(z29Var.K);
                                            return;
                                        }
                                        return;
                                    default:
                                        x29 x29Var4 = z29Var.c;
                                        if (x29Var4 != null) {
                                            x29Var4.g(z29Var.W);
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, this.e));
                    }
                } else if (i == this.N) {
                    li7.s1(this.currentAccount).Z3.edit().putInt("popup_" + str, 1).apply();
                    ((ga9) view).a(true, true);
                    View findViewWithTag = this.b.findViewWithTag(2);
                    if (findViewWithTag != null) {
                        ((ga9) findViewWithTag).a(false, true);
                    }
                } else if (i == this.O) {
                    li7.s1(this.currentAccount).Z3.edit().putInt("popup_" + str, 2).apply();
                    ((ga9) view).a(true, true);
                    View findViewWithTag2 = this.b.findViewWithTag(1);
                    if (findViewWithTag2 != null) {
                        ((ga9) findViewWithTag2).a(false, true);
                    }
                } else if (i == this.Q) {
                    ftb ftbVar3 = (ftb) view;
                    boolean z2 = ftbVar3.e.h;
                    boolean z3 = !z2;
                    ftbVar3.setChecked(z3);
                    SharedPreferences.Editor edit = li7.s1(this.currentAccount).Z3.edit();
                    if (this.b0 && !z2) {
                        edit.remove("stories_" + str);
                    } else {
                        edit.putBoolean("stories_" + str, z3);
                    }
                    edit.apply();
                    getNotificationsController().c0(this.f, this.h, true);
                }
            }
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
