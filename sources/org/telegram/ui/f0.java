package org.telegram.ui;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ThemeActivity;
public final class f0 extends t99 {
    public final Context c;
    public boolean d = true;
    public final ThemeActivity e;

    public f0(ThemeActivity themeActivity, Context context) {
        this.e = themeActivity;
        this.c = context;
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        int i = xa9Var.f;
        if (i == 0 || i == 1 || i == 4 || i == 7 || i == 10 || i == 11 || i == 12 || i == 14 || i == 18 || i == 20 || i == 21) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.e.L0;
    }

    @Override
    public final int d(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        ThemeActivity themeActivity = this.e;
        if (i != themeActivity.b0 && i != themeActivity.L && i != themeActivity.c0 && i != themeActivity.Z && i != themeActivity.Q && i != themeActivity.R && i != themeActivity.N && i != themeActivity.M) {
            if (i != themeActivity.g0 && i != themeActivity.a0 && i != themeActivity.w0 && i != themeActivity.C0 && i != themeActivity.I0) {
                if (i != themeActivity.s0 && i != themeActivity.W && i != themeActivity.d0 && i != themeActivity.P && i != themeActivity.i0 && i != themeActivity.o0 && i != themeActivity.l0 && i != themeActivity.K && i != themeActivity.K0 && i != themeActivity.A0 && i != themeActivity.D0 && i != themeActivity.E0 && i != themeActivity.F0) {
                    if (i != themeActivity.S && i != themeActivity.T && i != themeActivity.U && i != themeActivity.V) {
                        if (i != themeActivity.X && i != themeActivity.e0 && i != themeActivity.h0 && i != themeActivity.y && i != themeActivity.j0 && i != themeActivity.x && i != themeActivity.m0 && i != themeActivity.k0 && i != themeActivity.u0 && i != themeActivity.x0 && i != themeActivity.J0 && i != themeActivity.G0 && i != themeActivity.H0) {
                            if (i == themeActivity.f0) {
                                return 6;
                            }
                            if (i != themeActivity.Y && i != themeActivity.H && i != themeActivity.F) {
                                i2 = themeActivity.raiseToListenRow;
                                if (i != i2) {
                                    i3 = themeActivity.pauseOnRecordRow;
                                    if (i != i3 && i != themeActivity.E && i != themeActivity.t0) {
                                        i4 = themeActivity.pauseOnMediaRow;
                                        if (i != i4 && i != themeActivity.G) {
                                            i5 = themeActivity.sensitiveContentRow;
                                            if (i != i5) {
                                                i6 = themeActivity.textSizeRow;
                                                if (i == i6) {
                                                    return 8;
                                                }
                                                if (i != themeActivity.n0) {
                                                    i7 = themeActivity.nightThemeRow;
                                                    if (i != i7) {
                                                        i8 = themeActivity.browserRow;
                                                        if (i != i8) {
                                                            if (i == themeActivity.p0) {
                                                                return 11;
                                                            }
                                                            if (i != themeActivity.r0) {
                                                                i9 = themeActivity.bubbleRadiusRow;
                                                                if (i != i9) {
                                                                    i10 = themeActivity.backgroundRow;
                                                                    if (i != i10 && i != themeActivity.z0) {
                                                                        i11 = themeActivity.createNewThemeRow;
                                                                        if (i != i11) {
                                                                            i12 = themeActivity.liteModeRow;
                                                                            if (i != i12) {
                                                                                i13 = themeActivity.stickersRow;
                                                                                if (i != i13 && i != themeActivity.B0) {
                                                                                    if (i == themeActivity.v0) {
                                                                                        return 15;
                                                                                    }
                                                                                    if (i == themeActivity.y0) {
                                                                                        return 16;
                                                                                    }
                                                                                    if (i == themeActivity.q0) {
                                                                                        return 17;
                                                                                    }
                                                                                    if (i != themeActivity.I && i != themeActivity.J) {
                                                                                        i14 = themeActivity.appIconSelectorRow;
                                                                                        if (i != i14) {
                                                                                            i15 = themeActivity.changeUserColor;
                                                                                            if (i == i15) {
                                                                                                return 21;
                                                                                            }
                                                                                            return 1;
                                                                                        }
                                                                                        return 20;
                                                                                    }
                                                                                    return 19;
                                                                                }
                                                                                return 14;
                                                                            }
                                                                            return 14;
                                                                        }
                                                                        return 14;
                                                                    }
                                                                    return 14;
                                                                }
                                                                return 13;
                                                            }
                                                            return 12;
                                                        }
                                                        return 10;
                                                    }
                                                    return 10;
                                                }
                                                return 9;
                                            }
                                            return 7;
                                        }
                                        return 7;
                                    }
                                    return 7;
                                }
                                return 7;
                            }
                            return 7;
                        }
                        return 5;
                    }
                    return 4;
                }
                return 3;
            }
            return 2;
        }
        return 1;
    }

    @Override
    public final void t(xa9 xa9Var, int i) {
        int i2;
        int i3;
        String M0;
        String M02;
        boolean z;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        String M03;
        String M04;
        int i15 = xa9Var.f;
        View view = xa9Var.a;
        ThemeActivity themeActivity = this.e;
        boolean z2 = false;
        boolean z3 = true;
        if (i15 != 1) {
            if (i15 != 2) {
                if (i15 != 4) {
                    if (i15 != 5) {
                        if (i15 != 6) {
                            if (i15 != 7) {
                                if (i15 != 14) {
                                    if (i15 != 17) {
                                        if (i15 != 19) {
                                            if (i15 != 21) {
                                                switch (i15) {
                                                    case 10:
                                                        zq7 zq7Var = (zq7) view;
                                                        i13 = themeActivity.nightThemeRow;
                                                        if (i != i13) {
                                                            i14 = themeActivity.browserRow;
                                                            if (i == i14) {
                                                                zq7Var.b(nd6.M0(2131748931, null), nd6.M0(2131748930, null), 2131232035, themeActivity.getMessagesController().T2(), 0, false, true, false);
                                                                return;
                                                            }
                                                            return;
                                                        }
                                                        if (brb.o != 0) {
                                                            z2 = true;
                                                        }
                                                        if (z2) {
                                                            M03 = brb.A0();
                                                        } else {
                                                            M03 = nd6.M0(2131753744, "AutoNightThemeOff");
                                                        }
                                                        if (z2) {
                                                            int i16 = brb.o;
                                                            if (i16 == 1) {
                                                                M04 = nd6.M0(2131753748, "AutoNightScheduled");
                                                            } else if (i16 == 3) {
                                                                M04 = nd6.M0(2131753747, "AutoNightSystemDefault");
                                                            } else {
                                                                M04 = nd6.M0(2131753757, "AutoNightAdaptive");
                                                            }
                                                            M03 = te4.y(M04, " ", M03);
                                                        }
                                                        zq7Var.b(nd6.M0(2131753745, "AutoNightTheme"), M03, 2131231848, z2, 0, false, true, false);
                                                        return;
                                                    case 11:
                                                        if (this.d) {
                                                            themeActivity.c.C1(themeActivity.b.getMeasuredWidth());
                                                            this.d = false;
                                                            return;
                                                        }
                                                        return;
                                                    case 12:
                                                        u99 u99Var = (u99) view;
                                                        g0 g0Var = (g0) u99Var.getAdapter();
                                                        g0Var.f();
                                                        int indexOf = g0Var.e.indexOf(g0Var.d.i(false));
                                                        if (indexOf == -1) {
                                                            indexOf = g0Var.b() - 1;
                                                        }
                                                        if (indexOf != -1) {
                                                            ((v66) u99Var.getLayoutManager()).g1(indexOf, (themeActivity.b.getMeasuredWidth() / 2) - hm.L(42.0f));
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        return;
                                                }
                                            }
                                            ((s58) view).set(themeActivity.getUserConfig().f());
                                            return;
                                        }
                                        w49 w49Var = (w49) view;
                                        if (i == themeActivity.I) {
                                            w49Var.b("save media only from peer chats", "", true, false);
                                            return;
                                        } else {
                                            w49Var.b("save media from all chats", "", true, false);
                                            return;
                                        }
                                    }
                                    ((ie3) view).a();
                                    return;
                                }
                                tnb tnbVar = (tnb) view;
                                tnbVar.w = (byte) 48;
                                i8 = themeActivity.backgroundRow;
                                if (i == i8) {
                                    tnbVar.setSubtitle(null);
                                    int i17 = brb.q6;
                                    tnbVar.g(i17, i17);
                                    String M05 = nd6.M0(2131752499, null);
                                    i12 = themeActivity.changeUserColor;
                                    if (i12 >= 0) {
                                        z2 = true;
                                    }
                                    tnbVar.o(2131232072, M05, z2);
                                    return;
                                } else if (i != themeActivity.z0) {
                                    i9 = themeActivity.createNewThemeRow;
                                    if (i != i9) {
                                        i10 = themeActivity.liteModeRow;
                                        if (i != i10) {
                                            i11 = themeActivity.stickersRow;
                                            if (i == i11) {
                                                tnbVar.g(brb.J5, brb.G6);
                                                tnbVar.o(2131232044, nd6.M0(2131744482, null), true);
                                                tnbVar.setSubtitle(nd6.M0(2131744481, null));
                                                tnbVar.s = 64;
                                                tnbVar.w = (byte) 60;
                                                tnbVar.x = 20;
                                                return;
                                            } else if (i == themeActivity.B0) {
                                                tnbVar.g(brb.J5, brb.G6);
                                                tnbVar.o(2131232043, nd6.M0(2131744926, null), false);
                                                tnbVar.setSubtitle(nd6.M0(2131744952, null));
                                                tnbVar.s = 64;
                                                tnbVar.w = (byte) 60;
                                                tnbVar.x = 20;
                                                return;
                                            } else {
                                                return;
                                            }
                                        }
                                        tnbVar.g(brb.J5, brb.G6);
                                        tnbVar.o(2131232020, nd6.M0(2131748588, null), true);
                                        tnbVar.setSubtitle(nd6.M0(2131748587, null));
                                        tnbVar.w = (byte) 60;
                                        tnbVar.s = 64;
                                        tnbVar.x = 20;
                                        return;
                                    }
                                    tnbVar.setSubtitle(null);
                                    int i18 = brb.q6;
                                    tnbVar.g(i18, i18);
                                    tnbVar.o(2131232103, nd6.M0(2131751645, null), false);
                                    return;
                                } else {
                                    tnbVar.setSubtitle(null);
                                    int i19 = brb.q6;
                                    tnbVar.g(i19, i19);
                                    tnbVar.o(2131232406, nd6.M0(2131751214, null), true);
                                    return;
                                }
                            }
                            xnb xnbVar = (xnb) view;
                            if (i == themeActivity.Y) {
                                xnbVar.f(nd6.M0(2131753752, "AutoNightLocation"), brb.p, true);
                                return;
                            } else if (i == themeActivity.O) {
                                xnbVar.f(nd6.M0(2131751090, "EnableAnimations"), ye7.f1().getBoolean("view_animations", true), true);
                                return;
                            } else if (i == themeActivity.H) {
                                xnbVar.f(nd6.M0(2131745328, "SendByEnter"), ye7.f1().getBoolean("send_by_enter", false), true);
                                return;
                            } else if (i != themeActivity.F) {
                                i4 = themeActivity.raiseToListenRow;
                                if (i == i4) {
                                    xnbVar.g(nd6.M0(2131746122, "RaiseToListen"), nd6.M0(2131746121, "RaiseToListenInfo"), rha.p0, true, true);
                                    return;
                                } else if (i != themeActivity.G) {
                                    i5 = themeActivity.pauseOnRecordRow;
                                    if (i != i5) {
                                        i6 = themeActivity.pauseOnMediaRow;
                                        if (i == i6) {
                                            xnbVar.f(nd6.M0(2131747127, null), rha.C0, true);
                                            return;
                                        } else if (i != themeActivity.E) {
                                            i7 = themeActivity.sensitiveContentRow;
                                            if (i == i7) {
                                                xnbVar.g(nd6.M0(2131745026, null), nd6.M0(2131745025, null), themeActivity.getMessagesController().h5(), true, true);
                                                return;
                                            } else if (i == themeActivity.t0) {
                                                xnbVar.f(nd6.M0(2131753636, "BlurInChat"), rha.f(), true);
                                                return;
                                            } else {
                                                return;
                                            }
                                        } else {
                                            xnbVar.g(nd6.M0(2131751371, "DirectShare"), nd6.M0(2131751370, "DirectShareInfo"), rha.u0, false, true);
                                            return;
                                        }
                                    }
                                    xnbVar.g(nd6.M0(2131747126, null), nd6.M0(2131747125, "PauseMusicOnRecordInfo"), rha.B0, true, true);
                                    return;
                                } else {
                                    xnbVar.g(nd6.M0(2131747948, "NextMediaTap"), nd6.M0(2131747947, "NextMediaTapInfo"), rha.q0, true, true);
                                    return;
                                }
                            } else {
                                xnbVar.g(nd6.M0(2131746120, "RaiseToSpeak"), nd6.M0(2131746119, "RaiseToSpeakInfo"), rha.o0, true, true);
                                return;
                            }
                        }
                        ((c01) view).setProgress(brb.q);
                        return;
                    }
                    fh5 fh5Var = (fh5) view;
                    if (i == themeActivity.X) {
                        fh5Var.setText(nd6.M0(2131753749, "AutoNightSchedule"));
                        return;
                    } else if (i == themeActivity.e0) {
                        fh5Var.setText(nd6.M0(2131753756, "AutoNightBrightness"));
                        return;
                    } else if (i == themeActivity.h0) {
                        fh5Var.setText(nd6.M0(2131753750, "AutoNightPreferred"));
                        return;
                    } else if (i == themeActivity.y) {
                        fh5Var.setText(nd6.M0(2131745679, "SETTINGS"));
                        return;
                    } else if (i == themeActivity.j0) {
                        if (themeActivity.f == 3) {
                            fh5Var.setText(nd6.M0(2131752788, "BuildMyOwnTheme"));
                            return;
                        } else {
                            fh5Var.setText(nd6.M0(2131751944, "ColorTheme"));
                            return;
                        }
                    } else if (i == themeActivity.x) {
                        fh5Var.setText(nd6.M0(2131743812, "TextSizeHeader"));
                        return;
                    } else if (i == themeActivity.m0) {
                        fh5Var.setText(nd6.M0(2131752158, "ChatList"));
                        return;
                    } else if (i == themeActivity.k0) {
                        fh5Var.setText(nd6.M0(2131752789, "BubbleRadius"));
                        return;
                    } else if (i == themeActivity.u0) {
                        fh5Var.setText(nd6.M0(2131752155, "ChatListSwipeGesture"));
                        return;
                    } else if (i == themeActivity.x0) {
                        fh5Var.setText(nd6.M0(2131745347, "SelectTheme"));
                        return;
                    } else if (i == themeActivity.J0) {
                        fh5Var.setText(nd6.M0(2131754201, null));
                        return;
                    } else if (i == themeActivity.H0) {
                        fh5Var.setText(nd6.M0(2131747460, "OtherSettings"));
                        return;
                    } else if (i == themeActivity.G0) {
                        fh5Var.setText(nd6.M0(2131748382, "MediaAndSoundSettings"));
                        return;
                    } else {
                        return;
                    }
                }
                dub dubVar = (dub) view;
                if (i == themeActivity.S) {
                    String M06 = nd6.M0(2131753754, "AutoNightDisabled");
                    if (brb.o == 0) {
                        z2 = true;
                    }
                    dubVar.a(M06, z2, true);
                    return;
                } else if (i == themeActivity.T) {
                    String M07 = nd6.M0(2131753748, "AutoNightScheduled");
                    if (brb.o == 1) {
                        z2 = true;
                    }
                    dubVar.a(M07, z2, true);
                    return;
                } else if (i == themeActivity.U) {
                    String M08 = nd6.M0(2131753757, "AutoNightAdaptive");
                    if (brb.o == 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (themeActivity.V != -1) {
                        z2 = true;
                    }
                    dubVar.a(M08, z, z2);
                    return;
                } else if (i == themeActivity.V) {
                    String M09 = nd6.M0(2131753747, "AutoNightSystemDefault");
                    if (brb.o != 3) {
                        z3 = false;
                    }
                    dubVar.a(M09, z3, false);
                    return;
                } else {
                    return;
                }
            }
            job jobVar = (job) view;
            jobVar.setFixedSize(0);
            if (i == themeActivity.g0) {
                jobVar.setText(nd6.a0("AutoNightBrightnessInfo", null, 2131753755, Integer.valueOf((int) (brb.q * 100.0f))));
                return;
            } else if (i == themeActivity.a0) {
                jobVar.setText(ThemeActivity.x0());
                return;
            } else if (i == themeActivity.w0) {
                jobVar.setText(nd6.M0(2131752154, "ChatListSwipeGestureInfo"));
                return;
            } else if (i == themeActivity.I0) {
                jobVar.setText(nd6.M0(2131748587, "LiteModeInfo"));
                return;
            } else {
                jobVar.setFixedSize(12);
                jobVar.setText("");
                return;
            }
        }
        rpb rpbVar = (rpb) view;
        i2 = themeActivity.nightThemeRow;
        if (i == i2) {
            if (brb.o != 0 && brb.J != null) {
                rpbVar.c(nd6.M0(2131753745, null), brb.A0(), false, false);
            } else {
                rpbVar.c(nd6.M0(2131753745, null), nd6.M0(2131753744, null), false, false);
            }
        } else if (i == themeActivity.b0) {
            int i20 = brb.r;
            int i21 = i20 / 60;
            rpbVar.c(nd6.M0(2131753753, "AutoNightFrom"), String.format("%02d:%02d", Integer.valueOf(i21), Integer.valueOf(i20 - (i21 * 60))), false, true);
        } else if (i == themeActivity.c0) {
            int i22 = brb.s;
            int i23 = i22 / 60;
            rpbVar.c(nd6.M0(2131753743, "AutoNightTo"), String.format("%02d:%02d", Integer.valueOf(i23), Integer.valueOf(i22 - (i23 * 60))), false, false);
        } else if (i == themeActivity.Z) {
            rpbVar.c(nd6.M0(2131753742, "AutoNightUpdateLocation"), brb.w, false, false);
        } else if (i == themeActivity.R) {
            int i24 = ye7.f1().getInt("sortContactsBy", 0);
            if (i24 == 0) {
                M02 = nd6.M0(2131751533, "Default");
            } else if (i24 == 1) {
                M02 = nd6.M0(2131744983, "FirstName");
            } else {
                M02 = nd6.M0(2131744982, "LastName");
            }
            rpbVar.c(nd6.M0(2131744987, "SortBy"), M02, false, true);
        } else if (i == themeActivity.Q) {
            rpbVar.b(nd6.M0(2131748986, "ImportContacts"), true);
        } else if (i == themeActivity.L) {
            int i25 = rha.o1;
            if (i25 == 0) {
                M0 = nd6.M0(2131751299, "DistanceUnitsAutomatic");
            } else if (i25 == 1) {
                M0 = nd6.M0(2131751298, "DistanceUnitsKilometers");
            } else {
                M0 = nd6.M0(2131751297, "DistanceUnitsMiles");
            }
            String M010 = nd6.M0(2131751300, "DistanceUnits");
            boolean z4 = themeActivity.Q0;
            if (themeActivity.F0 < 0) {
                z3 = false;
            }
            rpbVar.c(M010, M0, z4, z3);
            themeActivity.Q0 = false;
        } else if (i == themeActivity.M) {
            rpbVar.c(nd6.M0(2131745495, null), ty9.a().a, themeActivity.R0, false);
        } else if (i == themeActivity.N) {
            String M011 = nd6.M0(2131748161, null);
            if (rha.r0) {
                i3 = 2131748159;
            } else {
                i3 = 2131748160;
            }
            rpbVar.c(M011, nd6.M0(i3, null), themeActivity.P0, false);
            themeActivity.P0 = false;
        }
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        ?? frameLayout;
        int i2;
        int i3;
        float f;
        srb srbVar;
        boolean z;
        int i4;
        boolean z2;
        int i5;
        int i6;
        qm5 qm5Var;
        int i7;
        int i8;
        int i9 = 3;
        float f2 = 21.0f;
        ThemeActivity themeActivity = this.e;
        Context context = this.c;
        switch (i) {
            case 1:
                srbVar = new rpb(context);
                break;
            case 2:
                srbVar = new job(context);
                break;
            case 3:
                srbVar = new kfa(context, (mk9) null);
                break;
            case 4:
                frameLayout = new FrameLayout(context);
                frameLayout.setWillNotDraw(false);
                TextView textView = new TextView(context);
                frameLayout.a = textView;
                asb.X(textView, brb.G6, null);
                um8.w(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                if (nd6.a0) {
                    i2 = 5;
                } else {
                    i2 = 3;
                }
                textView.setGravity(i2 | 16);
                boolean z3 = nd6.a0;
                if (z3) {
                    i3 = 5;
                } else {
                    i3 = 3;
                }
                int i10 = i3 | 48;
                if (z3) {
                    f = 71.0f;
                } else {
                    f = 21.0f;
                }
                if (!z3) {
                    f2 = 23.0f;
                }
                frameLayout.addView(textView, dve.d(-1, -1.0f, i10, f, 0.0f, f2, 0.0f));
                ImageView imageView = new ImageView(context);
                frameLayout.b = imageView;
                asb.s(imageView, brb.Di, null, PorterDuff.Mode.MULTIPLY);
                imageView.setImageResource(2131232779);
                if (!nd6.a0) {
                    i9 = 5;
                }
                frameLayout.addView(imageView, dve.d(19, 14.0f, i9 | 16, 23.0f, 0.0f, 23.0f, 0.0f));
                srbVar = frameLayout;
                break;
            case 5:
                srbVar = new fh5(context);
                break;
            case 6:
                srbVar = new prb(this, context);
                break;
            case 7:
                srbVar = new xnb(context);
                break;
            case 8:
                srbVar = new trb(themeActivity, context);
                break;
            case 9:
                frameLayout = new qrb(context, (byte) 0);
                frameLayout.b = new tb2[2];
                frameLayout.setOrientation(0);
                frameLayout.setPadding(hm.L(21.0f), hm.L(10.0f), hm.L(21.0f), 0);
                int i11 = 0;
                while (true) {
                    tb2[] tb2VarArr = (tb2[]) frameLayout.b;
                    if (i11 < tb2VarArr.length) {
                        if (i11 == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        tb2 tb2Var = new tb2(context, (byte) 0);
                        tb2Var.b = new RectF();
                        TextPaint textPaint = new TextPaint(1);
                        tb2Var.e = textPaint;
                        tb2Var.setWillNotDraw(false);
                        tb2Var.c = z;
                        if (z) {
                            i4 = 2131752156;
                        } else {
                            i4 = 2131752157;
                        }
                        tb2Var.setContentDescription(nd6.M0(i4, null));
                        textPaint.setTextSize(hm.L(13.0f));
                        sb2 sb2Var = new sb2(tb2Var, context);
                        tb2Var.d = sb2Var;
                        sb2Var.setSize(hm.L(20.0f));
                        tb2Var.addView(sb2Var, dve.d(22, 22.0f, 53, 0.0f, 26.0f, 10.0f, 0.0f));
                        boolean z4 = rha.l1;
                        if (!z ? !z4 : z4) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        sb2Var.a(z2, false);
                        tb2VarArr[i11] = tb2Var;
                        tb2 tb2Var2 = ((tb2[]) frameLayout.b)[i11];
                        if (i11 == 1) {
                            i5 = 10;
                        } else {
                            i5 = 0;
                        }
                        frameLayout.addView(tb2Var2, dve.m(0.5f, -1, -1, i5, 0, 0));
                        ((tb2[]) frameLayout.b)[i11].setOnClickListener(new v6((byte) 3, frameLayout, z));
                        i11++;
                    } else {
                        srbVar = frameLayout;
                        break;
                    }
                }
            case 10:
                srbVar = new zq7(this.c, 21, 60, true, null);
                break;
            case 11:
                this.d = true;
                rrb rrbVar = new rrb(this, this.c, themeActivity, themeActivity.f, themeActivity.e, themeActivity.d);
                themeActivity.c = rrbVar;
                rrbVar.setDrawDivider(themeActivity.w);
                themeActivity.c.setFocusable(false);
                View view = themeActivity.c;
                view.setLayoutParams(new ja9(-1, hm.L(148.0f)));
                srbVar = view;
                break;
            case 12:
                final srb srbVar2 = new srb(context, null, (byte) 0);
                srbVar2.setFocusable(false);
                srbVar2.setItemAnimator(null);
                srbVar2.setLayoutAnimation(null);
                srbVar2.setPadding(hm.L(11.0f), 0, hm.L(11.0f), 0);
                srbVar2.setClipToPadding(false);
                v66 v66Var = new v66();
                v66Var.i1(0);
                srbVar2.setLayoutManager(v66Var);
                final g0 g0Var = new g0(themeActivity, context);
                srbVar2.setAdapter(g0Var);
                srbVar2.setOnItemClickListener(new i99() {
                    @Override
                    public final void d(int i12, View view2) {
                        arb B0;
                        boolean z5;
                        boolean z6;
                        boolean z7;
                        boolean z8;
                        ThemeActivity themeActivity2 = f0.this.e;
                        byte b = themeActivity2.f;
                        if (b == 1) {
                            B0 = brb.J;
                        } else {
                            B0 = brb.B0();
                        }
                        arb arbVar = B0;
                        g0 g0Var2 = g0Var;
                        if (i12 == g0Var2.b() - 1) {
                            if (b == 1) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            themeActivity2.presentFragment(new stb(arbVar, false, 1, false, z8));
                        } else {
                            zqb zqbVar = (zqb) g0Var2.e.get(i12);
                            int i13 = arbVar.Z;
                            int i14 = zqbVar.a;
                            if (i13 != i14) {
                                if (b == 1) {
                                    z7 = true;
                                } else {
                                    z7 = false;
                                }
                                brb.I1(arbVar, z7, i14, view2);
                                j04.q(arbVar, zqbVar.a);
                                brb.K1(themeActivity2);
                            } else {
                                if (i14 >= 100) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                if (b == 1) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                themeActivity2.presentFragment(new stb(arbVar, false, 1, z5, z6));
                            }
                        }
                        int left = view2.getLeft();
                        int right = view2.getRight();
                        int L = hm.L(52.0f);
                        int i15 = left - L;
                        srb srbVar3 = srbVar2;
                        if (i15 < 0) {
                            srbVar3.y0(i15, 0, null);
                        } else {
                            int i16 = right + L;
                            if (i16 > srbVar3.getMeasuredWidth()) {
                                srbVar3.y0(i16 - srbVar3.getMeasuredWidth(), 0, null);
                            }
                        }
                        int childCount = srbVar3.getChildCount();
                        for (int i17 = 0; i17 < childCount; i17++) {
                            View childAt = srbVar3.getChildAt(i17);
                            if (childAt instanceof ThemeActivity.InnerAccentView) {
                                ((ThemeActivity.InnerAccentView) childAt).a(true);
                            }
                        }
                    }
                });
                srbVar2.setOnItemLongClickListener((k99) new sz9(this, g0Var, (byte) 11));
                srbVar2.setLayoutParams(new ja9(-1, hm.L(62.0f)));
                srbVar = srbVar2;
                break;
            case 13:
                srbVar = new nrb(themeActivity, context);
                break;
            case 14:
            case 18:
            default:
                srbVar = new tnb(context);
                break;
            case 15:
                i6 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                srbVar = new ljb(context, i6);
                break;
            case 16:
                qm5Var = ((org.telegram.ui.ActionBar.e) themeActivity).parentLayout;
                View d68Var = new d68(context, qm5Var, 0);
                d68Var.setImportantForAccessibility(4);
                srbVar = d68Var;
                break;
            case 17:
                View ie3Var = new ie3(context, themeActivity, themeActivity.f);
                ie3Var.setFocusable(false);
                ie3Var.setLayoutParams(new ja9(-1, -2));
                srbVar = ie3Var;
                break;
            case 19:
                srbVar = new w49(context, false);
                break;
            case 20:
                i7 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                ?? u99Var = new u99(context, null);
                u99Var.f3 = new ArrayList();
                u99Var.h3 = i7;
                u99Var.setPadding(0, hm.L(12.0f), 0, hm.L(12.0f));
                u99Var.setFocusable(false);
                u99Var.setItemAnimator(null);
                u99Var.setLayoutAnimation(null);
                v66 v66Var2 = new v66(0, false);
                u99Var.g3 = v66Var2;
                u99Var.setLayoutManager(v66Var2);
                u99Var.setAdapter(new js(u99Var, (byte) 0));
                u99Var.i(new ks(u99Var, (byte) 0));
                u99Var.setOnItemClickListener(new is((Object) u99Var, themeActivity, context, (byte) 0));
                u99Var.B1();
                srbVar = u99Var;
                break;
            case 21:
                i8 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                srbVar = new s58(i8, 0L, themeActivity.getResourceProvider(), this.c);
                break;
        }
        return new xa9(srbVar);
    }

    @Override
    public final void y(xa9 xa9Var) {
        boolean z;
        if (xa9Var.f == 4) {
            dub dubVar = (dub) xa9Var.a;
            if (xa9Var.b() == brb.o) {
                z = true;
            } else {
                z = false;
            }
            dubVar.setTypeChecked(z);
        }
    }
}
