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
public final class f0 extends qa9 {
    public final Context c;
    public boolean d = true;
    public final ThemeActivity e;

    public f0(ThemeActivity themeActivity, Context context) {
        this.e = themeActivity;
        this.c = context;
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        int i = ub9Var.f;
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
    public final void t(ub9 ub9Var, int i) {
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
        int i15 = ub9Var.f;
        View view = ub9Var.a;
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
                                                        wr7 wr7Var = (wr7) view;
                                                        i13 = themeActivity.nightThemeRow;
                                                        if (i != i13) {
                                                            i14 = themeActivity.browserRow;
                                                            if (i == i14) {
                                                                wr7Var.b(xd6.M0(2131748955, null), xd6.M0(2131748954, null), 2131232037, themeActivity.getMessagesController().S2(), 0, false, true, false);
                                                                return;
                                                            }
                                                            return;
                                                        }
                                                        if (xrb.o != 0) {
                                                            z2 = true;
                                                        }
                                                        if (z2) {
                                                            M03 = xrb.A0();
                                                        } else {
                                                            M03 = xd6.M0(2131753768, "AutoNightThemeOff");
                                                        }
                                                        if (z2) {
                                                            int i16 = xrb.o;
                                                            if (i16 == 1) {
                                                                M04 = xd6.M0(2131753772, "AutoNightScheduled");
                                                            } else if (i16 == 3) {
                                                                M04 = xd6.M0(2131753771, "AutoNightSystemDefault");
                                                            } else {
                                                                M04 = xd6.M0(2131753781, "AutoNightAdaptive");
                                                            }
                                                            M03 = uv6.o(M04, " ", M03);
                                                        }
                                                        wr7Var.b(xd6.M0(2131753769, "AutoNightTheme"), M03, 2131231850, z2, 0, false, true, false);
                                                        return;
                                                    case 11:
                                                        if (this.d) {
                                                            themeActivity.c.D1(themeActivity.b.getMeasuredWidth());
                                                            this.d = false;
                                                            return;
                                                        }
                                                        return;
                                                    case 12:
                                                        ra9 ra9Var = (ra9) view;
                                                        g0 g0Var = (g0) ra9Var.getAdapter();
                                                        g0Var.f();
                                                        int indexOf = g0Var.e.indexOf(g0Var.d.i(false));
                                                        if (indexOf == -1) {
                                                            indexOf = g0Var.b() - 1;
                                                        }
                                                        if (indexOf != -1) {
                                                            ((e76) ra9Var.getLayoutManager()).g1(indexOf, (themeActivity.b.getMeasuredWidth() / 2) - hl.M(42.0f));
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        return;
                                                }
                                            }
                                            ((q68) view).set(themeActivity.getUserConfig().f());
                                            return;
                                        }
                                        v59 v59Var = (v59) view;
                                        if (i == themeActivity.I) {
                                            v59Var.b("save media only from peer chats", "", true, false);
                                            return;
                                        } else {
                                            v59Var.b("save media from all chats", "", true, false);
                                            return;
                                        }
                                    }
                                    ((md3) view).a();
                                    return;
                                }
                                pob pobVar = (pob) view;
                                pobVar.w = (byte) 48;
                                i8 = themeActivity.backgroundRow;
                                if (i == i8) {
                                    pobVar.setSubtitle(null);
                                    int i17 = xrb.q6;
                                    pobVar.g(i17, i17);
                                    String M05 = xd6.M0(2131752523, null);
                                    i12 = themeActivity.changeUserColor;
                                    if (i12 >= 0) {
                                        z2 = true;
                                    }
                                    pobVar.o(2131232074, M05, z2);
                                    return;
                                } else if (i != themeActivity.z0) {
                                    i9 = themeActivity.createNewThemeRow;
                                    if (i != i9) {
                                        i10 = themeActivity.liteModeRow;
                                        if (i != i10) {
                                            i11 = themeActivity.stickersRow;
                                            if (i == i11) {
                                                pobVar.g(xrb.J5, xrb.G6);
                                                pobVar.o(2131232046, xd6.M0(2131744506, null), true);
                                                pobVar.setSubtitle(xd6.M0(2131744505, null));
                                                pobVar.s = 64;
                                                pobVar.w = (byte) 60;
                                                pobVar.x = 20;
                                                return;
                                            } else if (i == themeActivity.B0) {
                                                pobVar.g(xrb.J5, xrb.G6);
                                                pobVar.o(2131232045, xd6.M0(2131744950, null), false);
                                                pobVar.setSubtitle(xd6.M0(2131744976, null));
                                                pobVar.s = 64;
                                                pobVar.w = (byte) 60;
                                                pobVar.x = 20;
                                                return;
                                            } else {
                                                return;
                                            }
                                        }
                                        pobVar.g(xrb.J5, xrb.G6);
                                        pobVar.o(2131232022, xd6.M0(2131748612, null), true);
                                        pobVar.setSubtitle(xd6.M0(2131748611, null));
                                        pobVar.w = (byte) 60;
                                        pobVar.s = 64;
                                        pobVar.x = 20;
                                        return;
                                    }
                                    pobVar.setSubtitle(null);
                                    int i18 = xrb.q6;
                                    pobVar.g(i18, i18);
                                    pobVar.o(2131232105, xd6.M0(2131751669, null), false);
                                    return;
                                } else {
                                    pobVar.setSubtitle(null);
                                    int i19 = xrb.q6;
                                    pobVar.g(i19, i19);
                                    pobVar.o(2131232408, xd6.M0(2131751238, null), true);
                                    return;
                                }
                            }
                            tob tobVar = (tob) view;
                            if (i == themeActivity.Y) {
                                tobVar.f(xd6.M0(2131753776, "AutoNightLocation"), xrb.p, true);
                                return;
                            } else if (i == themeActivity.O) {
                                tobVar.f(xd6.M0(2131751114, "EnableAnimations"), ef7.e1().getBoolean("view_animations", true), true);
                                return;
                            } else if (i == themeActivity.H) {
                                tobVar.f(xd6.M0(2131745352, "SendByEnter"), ef7.e1().getBoolean("send_by_enter", false), true);
                                return;
                            } else if (i != themeActivity.F) {
                                i4 = themeActivity.raiseToListenRow;
                                if (i == i4) {
                                    tobVar.g(xd6.M0(2131746146, "RaiseToListen"), xd6.M0(2131746145, "RaiseToListenInfo"), qia.p0, true, true);
                                    return;
                                } else if (i != themeActivity.G) {
                                    i5 = themeActivity.pauseOnRecordRow;
                                    if (i != i5) {
                                        i6 = themeActivity.pauseOnMediaRow;
                                        if (i == i6) {
                                            tobVar.f(xd6.M0(2131747151, null), qia.C0, true);
                                            return;
                                        } else if (i != themeActivity.E) {
                                            i7 = themeActivity.sensitiveContentRow;
                                            if (i == i7) {
                                                tobVar.g(xd6.M0(2131745050, null), xd6.M0(2131745049, null), themeActivity.getMessagesController().g5(), true, true);
                                                return;
                                            } else if (i == themeActivity.t0) {
                                                tobVar.f(xd6.M0(2131753660, "BlurInChat"), qia.f(), true);
                                                return;
                                            } else {
                                                return;
                                            }
                                        } else {
                                            tobVar.g(xd6.M0(2131751395, "DirectShare"), xd6.M0(2131751394, "DirectShareInfo"), qia.u0, false, true);
                                            return;
                                        }
                                    }
                                    tobVar.g(xd6.M0(2131747150, null), xd6.M0(2131747149, "PauseMusicOnRecordInfo"), qia.B0, true, true);
                                    return;
                                } else {
                                    tobVar.g(xd6.M0(2131747972, "NextMediaTap"), xd6.M0(2131747971, "NextMediaTapInfo"), qia.q0, true, true);
                                    return;
                                }
                            } else {
                                tobVar.g(xd6.M0(2131746144, "RaiseToSpeak"), xd6.M0(2131746143, "RaiseToSpeakInfo"), qia.o0, true, true);
                                return;
                            }
                        }
                        ((dz0) view).setProgress(xrb.q);
                        return;
                    }
                    oh5 oh5Var = (oh5) view;
                    if (i == themeActivity.X) {
                        oh5Var.setText(xd6.M0(2131753773, "AutoNightSchedule"));
                        return;
                    } else if (i == themeActivity.e0) {
                        oh5Var.setText(xd6.M0(2131753780, "AutoNightBrightness"));
                        return;
                    } else if (i == themeActivity.h0) {
                        oh5Var.setText(xd6.M0(2131753774, "AutoNightPreferred"));
                        return;
                    } else if (i == themeActivity.y) {
                        oh5Var.setText(xd6.M0(2131745703, "SETTINGS"));
                        return;
                    } else if (i == themeActivity.j0) {
                        if (themeActivity.f == 3) {
                            oh5Var.setText(xd6.M0(2131752812, "BuildMyOwnTheme"));
                            return;
                        } else {
                            oh5Var.setText(xd6.M0(2131751968, "ColorTheme"));
                            return;
                        }
                    } else if (i == themeActivity.x) {
                        oh5Var.setText(xd6.M0(2131743836, "TextSizeHeader"));
                        return;
                    } else if (i == themeActivity.m0) {
                        oh5Var.setText(xd6.M0(2131752182, "ChatList"));
                        return;
                    } else if (i == themeActivity.k0) {
                        oh5Var.setText(xd6.M0(2131752813, "BubbleRadius"));
                        return;
                    } else if (i == themeActivity.u0) {
                        oh5Var.setText(xd6.M0(2131752179, "ChatListSwipeGesture"));
                        return;
                    } else if (i == themeActivity.x0) {
                        oh5Var.setText(xd6.M0(2131745371, "SelectTheme"));
                        return;
                    } else if (i == themeActivity.J0) {
                        oh5Var.setText(xd6.M0(2131754225, null));
                        return;
                    } else if (i == themeActivity.H0) {
                        oh5Var.setText(xd6.M0(2131747484, "OtherSettings"));
                        return;
                    } else if (i == themeActivity.G0) {
                        oh5Var.setText(xd6.M0(2131748406, "MediaAndSoundSettings"));
                        return;
                    } else {
                        return;
                    }
                }
                yub yubVar = (yub) view;
                if (i == themeActivity.S) {
                    String M06 = xd6.M0(2131753778, "AutoNightDisabled");
                    if (xrb.o == 0) {
                        z2 = true;
                    }
                    yubVar.a(M06, z2, true);
                    return;
                } else if (i == themeActivity.T) {
                    String M07 = xd6.M0(2131753772, "AutoNightScheduled");
                    if (xrb.o == 1) {
                        z2 = true;
                    }
                    yubVar.a(M07, z2, true);
                    return;
                } else if (i == themeActivity.U) {
                    String M08 = xd6.M0(2131753781, "AutoNightAdaptive");
                    if (xrb.o == 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (themeActivity.V != -1) {
                        z2 = true;
                    }
                    yubVar.a(M08, z, z2);
                    return;
                } else if (i == themeActivity.V) {
                    String M09 = xd6.M0(2131753771, "AutoNightSystemDefault");
                    if (xrb.o != 3) {
                        z3 = false;
                    }
                    yubVar.a(M09, z3, false);
                    return;
                } else {
                    return;
                }
            }
            fpb fpbVar = (fpb) view;
            fpbVar.setFixedSize(0);
            if (i == themeActivity.g0) {
                fpbVar.setText(xd6.a0("AutoNightBrightnessInfo", null, 2131753779, Integer.valueOf((int) (xrb.q * 100.0f))));
                return;
            } else if (i == themeActivity.a0) {
                fpbVar.setText(ThemeActivity.w0());
                return;
            } else if (i == themeActivity.w0) {
                fpbVar.setText(xd6.M0(2131752178, "ChatListSwipeGestureInfo"));
                return;
            } else if (i == themeActivity.I0) {
                fpbVar.setText(xd6.M0(2131748611, "LiteModeInfo"));
                return;
            } else {
                fpbVar.setFixedSize(12);
                fpbVar.setText("");
                return;
            }
        }
        oqb oqbVar = (oqb) view;
        i2 = themeActivity.nightThemeRow;
        if (i == i2) {
            if (xrb.o != 0 && xrb.J != null) {
                oqbVar.c(xd6.M0(2131753769, null), xrb.A0(), false, false);
            } else {
                oqbVar.c(xd6.M0(2131753769, null), xd6.M0(2131753768, null), false, false);
            }
        } else if (i == themeActivity.b0) {
            int i20 = xrb.r;
            int i21 = i20 / 60;
            oqbVar.c(xd6.M0(2131753777, "AutoNightFrom"), String.format("%02d:%02d", Integer.valueOf(i21), Integer.valueOf(i20 - (i21 * 60))), false, true);
        } else if (i == themeActivity.c0) {
            int i22 = xrb.s;
            int i23 = i22 / 60;
            oqbVar.c(xd6.M0(2131753767, "AutoNightTo"), String.format("%02d:%02d", Integer.valueOf(i23), Integer.valueOf(i22 - (i23 * 60))), false, false);
        } else if (i == themeActivity.Z) {
            oqbVar.c(xd6.M0(2131753766, "AutoNightUpdateLocation"), xrb.w, false, false);
        } else if (i == themeActivity.R) {
            int i24 = ef7.e1().getInt("sortContactsBy", 0);
            if (i24 == 0) {
                M02 = xd6.M0(2131751557, "Default");
            } else if (i24 == 1) {
                M02 = xd6.M0(2131745007, "FirstName");
            } else {
                M02 = xd6.M0(2131745006, "LastName");
            }
            oqbVar.c(xd6.M0(2131745011, "SortBy"), M02, false, true);
        } else if (i == themeActivity.Q) {
            oqbVar.b(xd6.M0(2131749010, "ImportContacts"), true);
        } else if (i == themeActivity.L) {
            int i25 = qia.o1;
            if (i25 == 0) {
                M0 = xd6.M0(2131751323, "DistanceUnitsAutomatic");
            } else if (i25 == 1) {
                M0 = xd6.M0(2131751322, "DistanceUnitsKilometers");
            } else {
                M0 = xd6.M0(2131751321, "DistanceUnitsMiles");
            }
            String M010 = xd6.M0(2131751324, "DistanceUnits");
            boolean z4 = themeActivity.Q0;
            if (themeActivity.F0 < 0) {
                z3 = false;
            }
            oqbVar.c(M010, M0, z4, z3);
            themeActivity.Q0 = false;
        } else if (i == themeActivity.M) {
            oqbVar.c(xd6.M0(2131745519, null), sz9.a().a, themeActivity.R0, false);
        } else if (i == themeActivity.N) {
            String M011 = xd6.M0(2131748185, null);
            if (qia.r0) {
                i3 = 2131748183;
            } else {
                i3 = 2131748184;
            }
            oqbVar.c(M011, xd6.M0(i3, null), themeActivity.P0, false);
            themeActivity.P0 = false;
        }
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        ?? frameLayout;
        int i2;
        int i3;
        float f;
        nsb nsbVar;
        boolean z;
        int i4;
        boolean z2;
        int i5;
        int i6;
        zm5 zm5Var;
        int i7;
        int i8;
        int i9 = 3;
        float f2 = 21.0f;
        ThemeActivity themeActivity = this.e;
        Context context = this.c;
        switch (i) {
            case 1:
                nsbVar = new oqb(context);
                break;
            case 2:
                nsbVar = new fpb(context);
                break;
            case 3:
                nsbVar = new kga(context, (jl9) null);
                break;
            case 4:
                frameLayout = new FrameLayout(context);
                frameLayout.setWillNotDraw(false);
                TextView textView = new TextView(context);
                frameLayout.a = textView;
                vsb.X(textView, xrb.G6, null);
                tn8.w(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                if (xd6.a0) {
                    i2 = 5;
                } else {
                    i2 = 3;
                }
                textView.setGravity(i2 | 16);
                boolean z3 = xd6.a0;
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
                frameLayout.addView(textView, rwe.d(-1, -1.0f, i10, f, 0.0f, f2, 0.0f));
                ImageView imageView = new ImageView(context);
                frameLayout.b = imageView;
                vsb.s(imageView, xrb.Di, null, PorterDuff.Mode.MULTIPLY);
                imageView.setImageResource(2131232781);
                if (!xd6.a0) {
                    i9 = 5;
                }
                frameLayout.addView(imageView, rwe.d(19, 14.0f, i9 | 16, 23.0f, 0.0f, 23.0f, 0.0f));
                nsbVar = frameLayout;
                break;
            case 5:
                nsbVar = new oh5(context);
                break;
            case 6:
                nsbVar = new ksb(this, context);
                break;
            case 7:
                nsbVar = new tob(context);
                break;
            case 8:
                nsbVar = new osb(themeActivity, context);
                break;
            case 9:
                frameLayout = new lsb(context, (byte) 0);
                frameLayout.b = new xa2[2];
                frameLayout.setOrientation(0);
                frameLayout.setPadding(hl.M(21.0f), hl.M(10.0f), hl.M(21.0f), 0);
                int i11 = 0;
                while (true) {
                    xa2[] xa2VarArr = (xa2[]) frameLayout.b;
                    if (i11 < xa2VarArr.length) {
                        if (i11 == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        xa2 xa2Var = new xa2(context, (byte) 0);
                        xa2Var.b = new RectF();
                        TextPaint textPaint = new TextPaint(1);
                        xa2Var.e = textPaint;
                        xa2Var.setWillNotDraw(false);
                        xa2Var.c = z;
                        if (z) {
                            i4 = 2131752180;
                        } else {
                            i4 = 2131752181;
                        }
                        xa2Var.setContentDescription(xd6.M0(i4, null));
                        textPaint.setTextSize(hl.M(13.0f));
                        wa2 wa2Var = new wa2(xa2Var, context);
                        xa2Var.d = wa2Var;
                        wa2Var.setSize(hl.M(20.0f));
                        xa2Var.addView(wa2Var, rwe.d(22, 22.0f, 53, 0.0f, 26.0f, 10.0f, 0.0f));
                        boolean z4 = qia.l1;
                        if (!z ? !z4 : z4) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        wa2Var.a(z2, false);
                        xa2VarArr[i11] = xa2Var;
                        xa2 xa2Var2 = ((xa2[]) frameLayout.b)[i11];
                        if (i11 == 1) {
                            i5 = 10;
                        } else {
                            i5 = 0;
                        }
                        frameLayout.addView(xa2Var2, rwe.m(0.5f, -1, -1, i5, 0, 0));
                        ((xa2[]) frameLayout.b)[i11].setOnClickListener(new v6((byte) 3, frameLayout, z));
                        i11++;
                    } else {
                        nsbVar = frameLayout;
                        break;
                    }
                }
            case 10:
                nsbVar = new wr7(this.c, 21, 60, true, null);
                break;
            case 11:
                this.d = true;
                msb msbVar = new msb(this, this.c, themeActivity, themeActivity.f, themeActivity.e, themeActivity.d);
                themeActivity.c = msbVar;
                msbVar.setDrawDivider(themeActivity.w);
                themeActivity.c.setFocusable(false);
                View view = themeActivity.c;
                view.setLayoutParams(new gb9(-1, hl.M(148.0f)));
                nsbVar = view;
                break;
            case 12:
                final nsb nsbVar2 = new nsb(context, null, (byte) 0);
                nsbVar2.setFocusable(false);
                nsbVar2.setItemAnimator(null);
                nsbVar2.setLayoutAnimation(null);
                nsbVar2.setPadding(hl.M(11.0f), 0, hl.M(11.0f), 0);
                nsbVar2.setClipToPadding(false);
                e76 e76Var = new e76();
                e76Var.i1(0);
                nsbVar2.setLayoutManager(e76Var);
                final g0 g0Var = new g0(themeActivity, context);
                nsbVar2.setAdapter(g0Var);
                nsbVar2.setOnItemClickListener(new fa9() {
                    @Override
                    public final void d(int i12, View view2) {
                        wrb B0;
                        boolean z5;
                        boolean z6;
                        boolean z7;
                        boolean z8;
                        ThemeActivity themeActivity2 = f0.this.e;
                        byte b = themeActivity2.f;
                        if (b == 1) {
                            B0 = xrb.J;
                        } else {
                            B0 = xrb.B0();
                        }
                        wrb wrbVar = B0;
                        g0 g0Var2 = g0Var;
                        if (i12 == g0Var2.b() - 1) {
                            if (b == 1) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            themeActivity2.presentFragment(new nub(wrbVar, false, 1, false, z8));
                        } else {
                            vrb vrbVar = (vrb) g0Var2.e.get(i12);
                            int i13 = wrbVar.Z;
                            int i14 = vrbVar.a;
                            if (i13 != i14) {
                                if (b == 1) {
                                    z7 = true;
                                } else {
                                    z7 = false;
                                }
                                xrb.I1(wrbVar, z7, i14, view2);
                                qz3.q(wrbVar, vrbVar.a);
                                xrb.K1(themeActivity2);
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
                                themeActivity2.presentFragment(new nub(wrbVar, false, 1, z5, z6));
                            }
                        }
                        int left = view2.getLeft();
                        int right = view2.getRight();
                        int M = hl.M(52.0f);
                        int i15 = left - M;
                        nsb nsbVar3 = nsbVar2;
                        if (i15 < 0) {
                            nsbVar3.z0(i15, 0, null);
                        } else {
                            int i16 = right + M;
                            if (i16 > nsbVar3.getMeasuredWidth()) {
                                nsbVar3.z0(i16 - nsbVar3.getMeasuredWidth(), 0, null);
                            }
                        }
                        int childCount = nsbVar3.getChildCount();
                        for (int i17 = 0; i17 < childCount; i17++) {
                            View childAt = nsbVar3.getChildAt(i17);
                            if (childAt instanceof ThemeActivity.InnerAccentView) {
                                ((ThemeActivity.InnerAccentView) childAt).a(true);
                            }
                        }
                    }
                });
                nsbVar2.setOnItemLongClickListener((ha9) new r0a(this, g0Var, (byte) 11));
                nsbVar2.setLayoutParams(new gb9(-1, hl.M(62.0f)));
                nsbVar = nsbVar2;
                break;
            case 13:
                nsbVar = new isb(themeActivity, context);
                break;
            case 14:
            case 18:
            default:
                nsbVar = new pob(context);
                break;
            case 15:
                i6 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                nsbVar = new ikb(context, i6);
                break;
            case 16:
                zm5Var = ((org.telegram.ui.ActionBar.e) themeActivity).parentLayout;
                View b78Var = new b78(context, zm5Var, 0);
                b78Var.setImportantForAccessibility(4);
                nsbVar = b78Var;
                break;
            case 17:
                View md3Var = new md3(context, themeActivity, themeActivity.f);
                md3Var.setFocusable(false);
                md3Var.setLayoutParams(new gb9(-1, -2));
                nsbVar = md3Var;
                break;
            case 19:
                nsbVar = new v59(context, false);
                break;
            case 20:
                i7 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                ?? ra9Var = new ra9(context, null);
                ra9Var.f3 = new ArrayList();
                ra9Var.h3 = i7;
                ra9Var.setPadding(0, hl.M(12.0f), 0, hl.M(12.0f));
                ra9Var.setFocusable(false);
                ra9Var.setItemAnimator(null);
                ra9Var.setLayoutAnimation(null);
                e76 e76Var2 = new e76(0, false);
                ra9Var.g3 = e76Var2;
                ra9Var.setLayoutManager(e76Var2);
                ra9Var.setAdapter(new jr(ra9Var, (byte) 0));
                ra9Var.i(new kr(ra9Var, (byte) 0));
                ra9Var.setOnItemClickListener(new ir((Object) ra9Var, themeActivity, context, (byte) 0));
                ra9Var.C1();
                nsbVar = ra9Var;
                break;
            case 21:
                i8 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                nsbVar = new q68(i8, 0L, themeActivity.getResourceProvider(), this.c);
                break;
        }
        return new ub9(nsbVar);
    }

    @Override
    public final void y(ub9 ub9Var) {
        boolean z;
        if (ub9Var.f == 4) {
            yub yubVar = (yub) ub9Var.a;
            if (ub9Var.b() == xrb.o) {
                z = true;
            } else {
                z = false;
            }
            yubVar.setTypeChecked(z);
        }
    }
}
