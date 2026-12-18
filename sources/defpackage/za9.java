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
public final class za9 extends e implements r18 {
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
    public bn9 b;
    public int b0;
    public xa9 c;
    public int c0;
    public AnimatorSet d;
    public int d0;
    public final f6c e;
    public boolean e0;
    public final long f;
    public boolean f0;
    public final long h;
    public final boolean n;
    public boolean r;
    public ya9 s;
    public db2 w;
    public int x;
    public int y;

    public za9(Bundle bundle, f6c f6cVar) {
        super(bundle);
        this.e = f6cVar;
        this.f = bundle.getLong("dialog_id");
        this.h = bundle.getLong("topic_id");
        this.n = bundle.getBoolean("exception", false);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(j6c.O7));
        hashSet.add(Integer.valueOf(j6c.N7));
        hashSet.add(Integer.valueOf(j6c.M7));
        hashSet.add(Integer.valueOf(j6c.L7));
        hashSet.add(Integer.valueOf(j6c.K7));
        hashSet.add(Integer.valueOf(j6c.J7));
        hashSet.add(Integer.valueOf(j6c.I7));
        hashSet.add(Integer.valueOf(j6c.D7));
        hashSet.add(Integer.valueOf(j6c.A6));
        hashSet.add(Integer.valueOf(j6c.t6));
        hashSet.add(Integer.valueOf(j6c.b7));
        hashSet.add(Integer.valueOf(j6c.a7));
        hashSet.add(Integer.valueOf(j6c.v6));
        hashSet.add(Integer.valueOf(j6c.C6));
        hashSet.add(Integer.valueOf(j6c.F6));
        hashSet.add(Integer.valueOf(j6c.X6));
        hashSet.add(Integer.valueOf(j6c.c6));
        hashSet.add(Integer.valueOf(j6c.n8));
        hashSet.add(Integer.valueOf(j6c.u8));
        hashSet.add(Integer.valueOf(j6c.m8));
        hashSet.add(Integer.valueOf(j6c.X5));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231248);
        long j = this.f;
        long j2 = this.h;
        String p = t38.p(j, j2, false);
        this.simpleActionBar.setActionBarMenuOnItemClick(new wa9(this, p));
        f6c f6cVar = this.e;
        db2 db2Var = new db2(context, null, false, f6cVar);
        this.w = db2Var;
        db2Var.setOccupyStatusBar(!cm.R1());
        if (j < 0) {
            if (j2 != 0) {
                TLRPC.TL_forumTopic f = getMessagesController().m4.f(-j, j2);
                lw4.p(this.w.getAvatarImageView(), f, false, true, f6cVar);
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
                this.simpleActionBar.setTitle(gz2.m(0, X1.first_name, X1.last_name));
            }
        }
        z2b z2bVar = this.simpleActionBar;
        if (this.n) {
            z2bVar.setSubtitle(on6.M0(2131747501, null));
            this.simpleActionBar.B(1, on6.M0(2131745550, null), null, null);
        } else {
            z2bVar.setSubtitle(on6.M0(2131751643, null));
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        bn9 bn9Var = new bn9(context, null);
        this.b = bn9Var;
        bn9Var.y1();
        this.b.setSectionsDrawBackground(true);
        frameLayout.addView(this.b, zdf.c(-1.0f, -1));
        bn9 bn9Var2 = this.b;
        xa9 xa9Var = new xa9(this, context);
        this.c = xa9Var;
        bn9Var2.setAdapter(xa9Var);
        this.b.setItemAnimator(null);
        this.b.setLayoutAnimation(null);
        this.b.setLayoutManager(new zs((byte) 14));
        this.b.setOnItemClickListener(new js((r18) this, context, (Object) p, (byte) 3));
        this.a = frameLayout;
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.h0) {
            try {
                this.c.f();
            } catch (Exception unused) {
            }
        }
    }

    @Override
    public final bn9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final f6c getResourceProvider() {
        return this.e;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        id2 id2Var = new id2(this, (byte) 7);
        arrayList.add(new o7c(this.b, 0, new Class[]{f3c.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, j6c.G6));
        arrayList.add(new o7c(this.b, 0, new Class[]{f3c.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, j6c.H6));
        arrayList.add(new o7c(this.b, 0, new Class[]{vtc.class}, new String[]{"statusColor"}, (Drawable[]) null, id2Var, j6c.s6));
        arrayList.add(new o7c(this.b, 0, new Class[]{vtc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, id2Var, j6c.h6));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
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
                        str = on6.M0(2131751558, null);
                    } else {
                        str = ringtone.getTitle(getParentActivity());
                    }
                } else if (uri.equals(Settings.System.DEFAULT_NOTIFICATION_URI)) {
                    str = on6.M0(2131744878, null);
                } else {
                    str = ringtone.getTitle(getParentActivity());
                }
                ringtone.stop();
            }
            SharedPreferences.Editor edit = ep7.s1(this.currentAccount).c4.edit();
            String p = t38.p(this.f, this.h, false);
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
            xa9 xa9Var = this.c;
            if (xa9Var != null) {
                if (i == 13) {
                    i3 = this.V;
                } else {
                    i3 = this.K;
                }
                xa9Var.g(i3);
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.za9.onFragmentCreate():boolean");
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (!this.f0) {
            String p = t38.p(this.f, this.h, false);
            SharedPreferences.Editor edit = ep7.s1(this.currentAccount).c4.edit();
            edit.putBoolean("custom_" + p, true).apply();
        }
        v18.f(this.currentAccount).n(this, v18.h0);
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        super.onInsets(i, i2, i3, i4);
        cm.y3(this.w.e, 0, ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() - cm.M(42.0f)) / 2) + this.mSystemInsets.b, cm.M(6.0f), 0);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        cm.E2(this.w.e);
        if (!this.n) {
            this.a.addView(this.w.e, zdf.e(42, 42, 53));
        }
        cm.y3(this.w.e, 0, ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() - cm.M(42.0f)) / 2) + this.mSystemInsets.b, cm.M(6.0f), 0);
    }

    public final void t0(String str) {
        this.f0 = true;
        SharedPreferences.Editor edit = ep7.s1(this.currentAccount).c4.edit();
        SharedPreferences.Editor putBoolean = edit.putBoolean("custom_" + str, false);
        putBoolean.remove("notify2_" + str).apply();
        finishFragment();
        ya9 ya9Var = this.s;
        if (ya9Var != null) {
            ya9Var.h();
        }
    }

    public final void u0(int i, int i2, String str) {
        SharedPreferences.Editor edit = ep7.s1(this.currentAccount).c4.edit();
        SharedPreferences.Editor putInt = edit.putInt("smart_max_count_" + str, i);
        putInt.putInt("smart_delay_" + str, i2).apply();
        xa9 xa9Var = this.c;
        if (xa9Var != null) {
            xa9Var.g(this.M);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(Context context, String str, View view, int i) {
        String str2;
        int v0;
        int v02;
        int v03;
        int v04;
        int v05;
        String str3;
        if (view.isEnabled()) {
            int i2 = this.b0;
            f6c f6cVar = this.e;
            Parcelable parcelable = null;
            if (i == i2) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f6cVar, context);
                String M0 = on6.M0(2131745705, null);
                ee eeVar = alertDialog$Builder.a;
                eeVar.V = M0;
                eeVar.X = on6.M0(2131745706, null);
                alertDialog$Builder.j(on6.M0(2131745721, null), new ua9(this, str));
                alertDialog$Builder.g(on6.M0(2131752564, null), null);
                showDialog(eeVar);
                TextView textView = (TextView) eeVar.d(-1);
                if (textView != null) {
                    m7c.X(textView, j6c.k7, null);
                }
            } else if (i == this.K) {
                Bundle bundle = new Bundle();
                bundle.putLong("dialog_id", this.f);
                bundle.putLong("topic_id", this.h);
                presentFragment(new l48(bundle, f6cVar));
            } else if (i == this.V) {
                try {
                    Intent intent = new Intent("android.intent.action.RINGTONE_PICKER");
                    intent.putExtra("android.intent.extra.ringtone.TYPE", 1);
                    intent.putExtra("android.intent.extra.ringtone.SHOW_DEFAULT", true);
                    intent.putExtra("android.intent.extra.ringtone.SHOW_SILENT", true);
                    intent.putExtra("android.intent.extra.ringtone.DEFAULT_URI", RingtoneManager.getDefaultUri(1));
                    SharedPreferences sharedPreferences = ep7.s1(this.currentAccount).c4;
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
                    pj4.g(e, true);
                }
            } else if (i == this.L) {
                Activity parentActivity = getParentActivity();
                Runnable runnable = new Runnable(this) {
                    public final za9 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r2;
                        za9 za9Var = this.b;
                        switch (b) {
                            case 0:
                                xa9 xa9Var = za9Var.c;
                                if (xa9Var != null) {
                                    xa9Var.g(za9Var.L);
                                    return;
                                }
                                return;
                            case 1:
                                xa9 xa9Var2 = za9Var.c;
                                if (xa9Var2 != null) {
                                    xa9Var2.g(za9Var.W);
                                    return;
                                }
                                return;
                            case 2:
                                xa9 xa9Var3 = za9Var.c;
                                if (xa9Var3 != null) {
                                    xa9Var3.g(za9Var.N);
                                    return;
                                }
                                return;
                            default:
                                xa9 xa9Var4 = za9Var.c;
                                if (xa9Var4 != null) {
                                    xa9Var4.g(za9Var.Z);
                                    return;
                                }
                                return;
                        }
                    }
                };
                Pattern pattern = ek.a;
                long j = this.f;
                if (j != 0) {
                    str3 = ny6.l(j, "vibrate_");
                } else {
                    str3 = "vibrate_messages";
                }
                showDialog(ek.V(parentActivity, j, this.h, str3, runnable, this.e));
            } else {
                int i3 = 2;
                if (i == this.I) {
                    f3c f3cVar = (f3c) view;
                    boolean z = !f3cVar.e.h;
                    this.r = z;
                    f3cVar.setChecked(z);
                    int childCount = this.b.getChildCount();
                    ArrayList arrayList = new ArrayList();
                    for (int i4 = 0; i4 < childCount; i4++) {
                        lm9 lm9Var = (lm9) this.b.W(this.b.getChildAt(i4));
                        int i5 = lm9Var.f;
                        View view2 = lm9Var.a;
                        int b = lm9Var.b();
                        if (b != this.I && b != this.b0) {
                            if (i5 != 0) {
                                if (i5 != 1) {
                                    if (i5 != 2) {
                                        if (i5 != 3) {
                                            if (i5 != 4) {
                                                if (i5 == 7 && b == this.J) {
                                                    ((f3c) view2).e(arrayList, this.r);
                                                }
                                            } else {
                                                ((ii9) view2).b(arrayList, this.r);
                                            }
                                        } else {
                                            ((h3c) view2).a(arrayList, this.r);
                                        }
                                    } else {
                                        ((r3c) view2).c(arrayList, this.r);
                                    }
                                } else {
                                    ((z4c) view2).a(arrayList, this.r);
                                }
                            } else {
                                ((qq5) view2).a(arrayList, this.r);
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
                        this.d.addListener(new t79(this, (byte) 1));
                        this.d.setDuration(150L);
                        this.d.start();
                    }
                } else if (i == this.J) {
                    f3c f3cVar2 = (f3c) view;
                    Switch r3 = f3cVar2.e;
                    ep7.s1(this.currentAccount).c4.edit().putBoolean(y40.i("content_preview_", str), !r3.h).apply();
                    f3cVar2.setChecked(!r3.h);
                } else if (i == this.W) {
                    showDialog(ek.V(getParentActivity(), this.f, this.h, y40.i("calls_vibrate_", str), new Runnable(this) {
                        public final za9 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b2 = r2;
                            za9 za9Var = this.b;
                            switch (b2) {
                                case 0:
                                    xa9 xa9Var = za9Var.c;
                                    if (xa9Var != null) {
                                        xa9Var.g(za9Var.L);
                                        return;
                                    }
                                    return;
                                case 1:
                                    xa9 xa9Var2 = za9Var.c;
                                    if (xa9Var2 != null) {
                                        xa9Var2.g(za9Var.W);
                                        return;
                                    }
                                    return;
                                case 2:
                                    xa9 xa9Var3 = za9Var.c;
                                    if (xa9Var3 != null) {
                                        xa9Var3.g(za9Var.N);
                                        return;
                                    }
                                    return;
                                default:
                                    xa9 xa9Var4 = za9Var.c;
                                    if (xa9Var4 != null) {
                                        xa9Var4.g(za9Var.Z);
                                        return;
                                    }
                                    return;
                            }
                        }
                    }, this.e));
                } else if (i == this.N) {
                    showDialog(ek.F(getParentActivity(), this.f, this.h, -1, new Runnable(this) {
                        public final za9 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b2 = r2;
                            za9 za9Var = this.b;
                            switch (b2) {
                                case 0:
                                    xa9 xa9Var = za9Var.c;
                                    if (xa9Var != null) {
                                        xa9Var.g(za9Var.L);
                                        return;
                                    }
                                    return;
                                case 1:
                                    xa9 xa9Var2 = za9Var.c;
                                    if (xa9Var2 != null) {
                                        xa9Var2.g(za9Var.W);
                                        return;
                                    }
                                    return;
                                case 2:
                                    xa9 xa9Var3 = za9Var.c;
                                    if (xa9Var3 != null) {
                                        xa9Var3.g(za9Var.N);
                                        return;
                                    }
                                    return;
                                default:
                                    xa9 xa9Var4 = za9Var.c;
                                    if (xa9Var4 != null) {
                                        xa9Var4.g(za9Var.Z);
                                        return;
                                    }
                                    return;
                            }
                        }
                    }, this.e));
                } else if (i == this.M) {
                    if (getParentActivity() != null) {
                        SharedPreferences sharedPreferences2 = ep7.s1(this.currentAccount).c4;
                        int f = ny6.f("smart_max_count_", str, sharedPreferences2, 2);
                        int f2 = ny6.f("smart_delay_", str, sharedPreferences2, 180);
                        if (f != 0) {
                            i3 = f;
                        }
                        Activity parentActivity2 = getParentActivity();
                        ua9 ua9Var = new ua9(this, str);
                        Pattern pattern2 = ek.a;
                        if (parentActivity2 != null) {
                            int i6 = j6c.d5;
                            if (f6cVar != null) {
                                v0 = f6cVar.f(i6);
                                v02 = f6cVar.f(j6c.b5);
                                f6cVar.f(j6c.sj);
                                f6cVar.f(j6c.wj);
                                f6cVar.f(j6c.y8);
                                f6cVar.f(j6c.A8);
                                f6cVar.f(j6c.c6);
                                v03 = f6cVar.f(j6c.Bi);
                                v04 = f6cVar.f(j6c.xi);
                                v05 = f6cVar.f(j6c.zi);
                            } else {
                                v0 = j6c.v0(null, i6, false);
                                v02 = j6c.v0(null, j6c.b5, false);
                                j6c.v0(null, j6c.sj, false);
                                j6c.v0(null, j6c.wj, false);
                                j6c.v0(null, j6c.y8, false);
                                j6c.v0(null, j6c.A8, false);
                                j6c.v0(null, j6c.c6, false);
                                v03 = j6c.v0(null, j6c.Bi, false);
                                v04 = j6c.v0(null, j6c.xi, false);
                                v05 = j6c.v0(null, j6c.zi, false);
                            }
                            int i7 = v04;
                            int i8 = v05;
                            sud sudVar = new sud(parentActivity2, f6cVar);
                            Object obj = sudVar.b;
                            ((jz0) obj).x0 = false;
                            s48 s48Var = new s48(parentActivity2, f6cVar);
                            s48Var.setMinValue(0);
                            s48Var.setMaxValue(10);
                            s48Var.setTextColor(v0);
                            s48Var.setValue(i3 - 1);
                            s48Var.setWrapSelectorWheel(false);
                            s48Var.setFormatter(new pd3((byte) 29));
                            s48 s48Var2 = new s48(parentActivity2, f6cVar);
                            s48Var2.setMinValue(0);
                            s48Var2.setMaxValue(10);
                            s48Var2.setTextColor(v0);
                            s48Var2.setValue((f2 / 60) - 1);
                            s48Var2.setWrapSelectorWheel(false);
                            s48Var2.setFormatter(new wg((byte) 0));
                            s48 s48Var3 = new s48(parentActivity2, f6cVar);
                            s48Var3.setMinValue(0);
                            s48Var3.setMaxValue(0);
                            s48Var3.setTextColor(v0);
                            s48Var3.setValue(0);
                            s48Var3.setWrapSelectorWheel(false);
                            s48Var3.setFormatter(new wg((byte) 1));
                            vi viVar = new vi(parentActivity2, s48Var, s48Var2, s48Var3, (byte) 5);
                            viVar.setOrientation(1);
                            FrameLayout frameLayout = new FrameLayout(parentActivity2);
                            viVar.addView(frameLayout, zdf.t(-1, -2, 51, 22, 0, 0, 4));
                            TextView textView2 = new TextView(parentActivity2);
                            textView2.setText(on6.M0(2131747727, null));
                            textView2.setTextColor(v0);
                            xv2.t(textView2, 1, 20.0f);
                            frameLayout.addView(textView2, zdf.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                            textView2.setOnTouchListener(new s8((byte) 5));
                            LinearLayout linearLayout = new LinearLayout(parentActivity2);
                            linearLayout.setOrientation(0);
                            linearLayout.setWeightSum(1.0f);
                            viVar.addView(linearLayout, zdf.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                            ac acVar = new ac(parentActivity2, (byte) 5);
                            linearLayout.addView(s48Var, zdf.l(0.4f, 0, 270));
                            linearLayout.addView(s48Var3, zdf.p(0, -2, 0.2f, 16));
                            linearLayout.addView(s48Var2, zdf.l(0.4f, 0, 270));
                            acVar.setPadding(cm.M(34.0f), 0, cm.M(34.0f), 0);
                            acVar.setGravity(17);
                            acVar.setTextColor(v03);
                            acVar.setTextSize(1, 14.0f);
                            acVar.setTypeface(cm.o());
                            int M = cm.M(8.0f);
                            acVar.setBackgroundDrawable(j6c.g0(M, M, M, M, i7, i8, i8));
                            acVar.setText(on6.M0(2131753852, null));
                            viVar.addView(acVar, zdf.t(-1, 48, 83, 16, 15, 16, 16));
                            wg wgVar = new wg((byte) 19);
                            s48Var.setOnValueChangedListener(wgVar);
                            s48Var2.setOnValueChangedListener(wgVar);
                            acVar.setOnClickListener(new xg(s48Var, s48Var2, ua9Var, sudVar, (byte) 0));
                            jz0 jz0Var = (jz0) obj;
                            jz0Var.Q = viVar;
                            jz0Var.show();
                            jz0Var.n0(v02);
                            jz0Var.E(v02);
                        }
                    }
                } else if (i == this.Z) {
                    if (getParentActivity() != null) {
                        showDialog(ek.t(getParentActivity(), this.f, this.h, -1, new Runnable(this) {
                            public final za9 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                byte b2 = r2;
                                za9 za9Var = this.b;
                                switch (b2) {
                                    case 0:
                                        xa9 xa9Var = za9Var.c;
                                        if (xa9Var != null) {
                                            xa9Var.g(za9Var.L);
                                            return;
                                        }
                                        return;
                                    case 1:
                                        xa9 xa9Var2 = za9Var.c;
                                        if (xa9Var2 != null) {
                                            xa9Var2.g(za9Var.W);
                                            return;
                                        }
                                        return;
                                    case 2:
                                        xa9 xa9Var3 = za9Var.c;
                                        if (xa9Var3 != null) {
                                            xa9Var3.g(za9Var.N);
                                            return;
                                        }
                                        return;
                                    default:
                                        xa9 xa9Var4 = za9Var.c;
                                        if (xa9Var4 != null) {
                                            xa9Var4.g(za9Var.Z);
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, this.e));
                    }
                } else if (i == this.Q) {
                    ep7.s1(this.currentAccount).c4.edit().putInt("popup_" + str, 1).apply();
                    ((ii9) view).a(true, true);
                    View findViewWithTag = this.b.findViewWithTag(2);
                    if (findViewWithTag != null) {
                        ((ii9) findViewWithTag).a(false, true);
                    }
                } else if (i == this.R) {
                    ep7.s1(this.currentAccount).c4.edit().putInt("popup_" + str, 2).apply();
                    ((ii9) view).a(true, true);
                    View findViewWithTag2 = this.b.findViewWithTag(1);
                    if (findViewWithTag2 != null) {
                        ((ii9) findViewWithTag2).a(false, true);
                    }
                } else if (i == this.T) {
                    f3c f3cVar3 = (f3c) view;
                    boolean z2 = f3cVar3.e.h;
                    boolean z3 = !z2;
                    f3cVar3.setChecked(z3);
                    SharedPreferences.Editor edit = ep7.s1(this.currentAccount).c4.edit();
                    if (this.e0 && !z2) {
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
}
