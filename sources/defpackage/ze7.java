package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.view.View;
import android.widget.LinearLayout;
import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class ze7 implements Runnable {
    public final byte a = 1;
    public final boolean b;
    public final Serializable c;
    public final boolean d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;
    public final Object r;
    public final Object s;

    public ze7(ef4 ef4Var, boolean z, String str, boolean z2, TLRPC.InputFile inputFile, TLRPC.InputEncryptedFile inputEncryptedFile, byte[] bArr, byte[] bArr2, yg4 yg4Var) {
        this.e = ef4Var;
        this.b = z;
        this.c = str;
        this.d = z2;
        this.f = inputFile;
        this.h = inputEncryptedFile;
        this.n = bArr;
        this.r = bArr2;
        this.s = yg4Var;
    }

    @Override
    public final void run() {
        yg4 yg4Var;
        yg4 yg4Var2;
        String str;
        TLRPC.TL_secureData tL_secureData;
        LinearLayout linearLayout;
        int i = 0;
        switch (this.a) {
            case 0:
                xi7 xi7Var = (xi7) this.e;
                e54 e54Var = (e) this.f;
                u11 u11Var = (u11) this.h;
                boolean[] zArr = (boolean[]) this.n;
                TLRPC.User user = (TLRPC.User) this.r;
                String str2 = (String) this.c;
                boolean z = this.b;
                boolean z2 = this.d;
                TL_bots.BotInfo[] botInfoArr = (TL_bots.BotInfo[]) this.s;
                if (e54Var == null) {
                    e54Var = LaunchActivity.S();
                }
                if (e54Var != null) {
                    if (u11Var != null) {
                        u11Var.b();
                    }
                    if (!zArr[0]) {
                        String E1 = xi7Var.E1(user.restriction_reason);
                        if (!TextUtils.isEmpty(E1)) {
                            xi7.g5(E1, e54Var);
                            return;
                        } else if (user.bot_has_main_app) {
                            long j = user.id;
                            if (e54Var instanceof kw1) {
                                j = ((kw1) e54Var).a();
                            } else if (e54Var instanceof ProfileActivity) {
                                j = ((ProfileActivity) e54Var).a();
                            }
                            if (e54Var.getParentLayout() instanceof ActionBarLayout) {
                                e54Var = ((ActionBarLayout) e54Var.getParentLayout()).getSheetFragment();
                            }
                            bm.w1(e54Var.getFragmentView());
                            n8d b = n8d.b(xi7Var.currentAccount, j, user.id, null, null, 4, 0, 0L, null, false, str2, user, 0, z, z2);
                            LaunchActivity launchActivity = LaunchActivity.H1;
                            if (launchActivity == null || launchActivity.O() == null || LaunchActivity.H1.O().l(b) == null) {
                                fy0 fy0Var = new fy0(e54Var.getContext(), e54Var.getResourceProvider());
                                fy0Var.B(true);
                                fy0Var.C0 = false;
                                fy0Var.m0 = e54Var.getParentActivity();
                                fy0Var.x(e54Var, b);
                                fy0Var.show();
                                return;
                            }
                            return;
                        } else {
                            TL_bots.BotInfo botInfo = botInfoArr[0];
                            if (botInfo != null && (botInfo.menu_button instanceof TL_bots.TL_botMenuButton)) {
                                if (e54Var.getParentLayout() instanceof ActionBarLayout) {
                                    e54Var = ((ActionBarLayout) e54Var.getParentLayout()).getSheetFragment();
                                }
                                TL_bots.TL_botMenuButton tL_botMenuButton = (TL_bots.TL_botMenuButton) botInfoArr[0].menu_button;
                                bm.w1(e54Var.getFragmentView());
                                int i2 = xi7Var.currentAccount;
                                long j2 = user.id;
                                n8d b2 = n8d.b(i2, j2, j2, tL_botMenuButton.text, tL_botMenuButton.url, 2, 0, 0L, null, false, str2, user, 0, z, z2);
                                LaunchActivity launchActivity2 = LaunchActivity.H1;
                                if (launchActivity2 == null || launchActivity2.O() == null || LaunchActivity.H1.O().l(b2) == null) {
                                    fy0 fy0Var2 = new fy0(e54Var.getContext(), e54Var.getResourceProvider());
                                    fy0Var2.B(false);
                                    fy0Var2.C0 = true;
                                    fy0Var2.m0 = e54Var.getParentActivity();
                                    fy0Var2.x(e54Var, b2);
                                    fy0Var2.show();
                                    return;
                                }
                                return;
                            }
                            e54Var.presentFragment(kw1.ga(user.id));
                            return;
                        }
                    }
                    return;
                }
                return;
            case 1:
                ef4 ef4Var = (ef4) this.e;
                boolean z3 = this.b;
                String str3 = (String) this.c;
                boolean z4 = this.d;
                TLRPC.InputFile inputFile = (TLRPC.InputFile) this.f;
                TLRPC.InputEncryptedFile inputEncryptedFile = (TLRPC.InputEncryptedFile) this.h;
                byte[] bArr = (byte[]) this.n;
                byte[] bArr2 = (byte[]) this.r;
                yg4 yg4Var3 = (yg4) this.s;
                hf4 hf4Var = ef4Var.d;
                if (z3) {
                    hf4Var.n.remove(str3);
                } else {
                    hf4Var.h.remove(str3);
                }
                hf4 hf4Var2 = ef4Var.d;
                if (z4) {
                    int i3 = hf4Var2.s - 1;
                    hf4Var2.s = i3;
                    if (i3 < 1 && (yg4Var2 = (yg4) hf4Var2.f.poll()) != null) {
                        ef4Var.d.s++;
                        yg4Var2.c();
                    }
                } else {
                    int i4 = hf4Var2.r - 1;
                    hf4Var2.r = i4;
                    if (i4 < 1 && (yg4Var = (yg4) hf4Var2.e.poll()) != null) {
                        ef4Var.d.r++;
                        yg4Var.c();
                    }
                }
                fs5 fs5Var = ef4Var.d.F;
                if (fs5Var != null) {
                    Utilities.d.b(new jt0(fs5Var, fs5Var.a, str3, inputFile, inputEncryptedFile, bArr, bArr2, yg4Var3.t));
                    return;
                }
                return;
            case 2:
                nt7 nt7Var = (nt7) this.e;
                boolean z5 = this.b;
                boolean z6 = this.d;
                sj7 sj7Var = (sj7) this.f;
                String str4 = (String) this.c;
                pa7 pa7Var = (pa7) this.h;
                CharacterStyle characterStyle = (CharacterStyle) this.n;
                ic6 ic6Var = (ic6) this.r;
                ArrayList arrayList = (ArrayList) this.s;
                if (z5 && !z6) {
                    sj7Var.run();
                    v11.p(str4);
                    return;
                } else if (!nt7Var.c(pa7Var, characterStyle)) {
                    nt7Var.f(ic6Var, pa7Var, arrayList, characterStyle, true);
                    return;
                } else {
                    return;
                }
            default:
                w88 w88Var = (w88) this.e;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
                q78 q78Var = (q78) this.h;
                boolean z7 = this.b;
                TLRPC.TL_secureRequiredType tL_secureRequiredType = (TLRPC.TL_secureRequiredType) this.n;
                TLRPC.TL_secureRequiredType tL_secureRequiredType2 = (TLRPC.TL_secureRequiredType) this.r;
                boolean z8 = this.d;
                ArrayList arrayList2 = (ArrayList) this.c;
                n78 n78Var = (n78) this.s;
                String str5 = null;
                if (tL_error != null) {
                    if (q78Var != null) {
                        String str6 = tL_error.text;
                        q78Var.b.A1();
                    }
                    w88Var.P1(kh6.M0(2131689472, null), tL_error.text);
                    return;
                }
                if (z7) {
                    if (tL_secureRequiredType != null) {
                        w88Var.K1(tL_secureRequiredType);
                    } else {
                        w88Var.K1(tL_secureRequiredType2);
                    }
                } else {
                    if (z8) {
                        w88Var.K1(tL_secureRequiredType2);
                    }
                    w88Var.K1(tL_secureRequiredType);
                }
                if (w88Var.b == 8) {
                    v88 v88Var = (v88) w88Var.r1.remove(tL_secureRequiredType2);
                    if (v88Var != null) {
                        w88Var.d0.removeView(v88Var);
                        View childAt = w88Var.d0.getChildAt(linearLayout.getChildCount() - 6);
                        if (childAt instanceof v88) {
                            ((v88) childAt).setNeedDivider(false);
                        }
                    }
                    w88Var.U1();
                } else {
                    if (tL_secureRequiredType != null && arrayList2 != null && arrayList2.size() > 1) {
                        int size = arrayList2.size();
                        int i5 = 0;
                        while (true) {
                            if (i5 < size) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType3 = (TLRPC.TL_secureRequiredType) arrayList2.get(i5);
                                TLRPC.TL_secureValue l1 = w88Var.l1(tL_secureRequiredType3, false);
                                if (l1 != null) {
                                    TLRPC.TL_secureData tL_secureData2 = l1.data;
                                    if (tL_secureData2 != null) {
                                        str = w88.a1(tL_secureData2.data, w88Var.b1(tL_secureData2.secret, tL_secureData2.data_hash), l1.data.data_hash);
                                    } else {
                                        str = null;
                                    }
                                    tL_secureRequiredType = tL_secureRequiredType3;
                                } else {
                                    i5++;
                                }
                            } else {
                                str = null;
                            }
                        }
                        if (tL_secureRequiredType == null) {
                            tL_secureRequiredType = (TLRPC.TL_secureRequiredType) arrayList2.get(0);
                        }
                    } else {
                        str = null;
                    }
                    if (z8) {
                        if (arrayList2 != null) {
                            i = arrayList2.size();
                        }
                        w88Var.O1(tL_secureRequiredType2, null, null, tL_secureRequiredType, str, z7, i);
                    } else {
                        String str7 = str;
                        TLRPC.TL_secureRequiredType tL_secureRequiredType4 = tL_secureRequiredType;
                        TLRPC.TL_secureValue l12 = w88Var.l1(tL_secureRequiredType2, false);
                        if (l12 != null && (tL_secureData = l12.data) != null) {
                            str5 = w88.a1(tL_secureData.data, w88Var.b1(tL_secureData.secret, tL_secureData.data_hash), l12.data.data_hash);
                        }
                        String str8 = str5;
                        if (arrayList2 != null) {
                            i = arrayList2.size();
                        }
                        w88Var.O1(tL_secureRequiredType2, null, str8, tL_secureRequiredType4, str7, z7, i);
                    }
                }
                if (n78Var != null) {
                    n78Var.run();
                    return;
                }
                return;
        }
    }

    public ze7(xi7 xi7Var, e eVar, u11 u11Var, boolean[] zArr, TLRPC.User user, String str, boolean z, boolean z2, TL_bots.BotInfo[] botInfoArr) {
        this.e = xi7Var;
        this.f = eVar;
        this.h = u11Var;
        this.n = zArr;
        this.r = user;
        this.c = str;
        this.b = z;
        this.d = z2;
        this.s = botInfoArr;
    }

    public ze7(nt7 nt7Var, boolean z, boolean z2, sj7 sj7Var, Activity activity, String str, pa7 pa7Var, CharacterStyle characterStyle, ic6 ic6Var, ArrayList arrayList) {
        this.e = nt7Var;
        this.b = z;
        this.d = z2;
        this.f = sj7Var;
        this.c = str;
        this.h = pa7Var;
        this.n = characterStyle;
        this.r = ic6Var;
        this.s = arrayList;
    }

    public ze7(w88 w88Var, TLRPC.TL_error tL_error, q78 q78Var, boolean z, TLRPC.TL_secureRequiredType tL_secureRequiredType, TLRPC.TL_secureRequiredType tL_secureRequiredType2, boolean z2, ArrayList arrayList, n78 n78Var) {
        this.e = w88Var;
        this.f = tL_error;
        this.h = q78Var;
        this.b = z;
        this.n = tL_secureRequiredType;
        this.r = tL_secureRequiredType2;
        this.d = z2;
        this.c = arrayList;
        this.s = n78Var;
    }
}
