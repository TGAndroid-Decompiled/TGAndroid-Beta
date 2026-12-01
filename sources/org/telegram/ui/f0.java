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
public final class f0 extends pb9 {
    public final Context c;
    public boolean d = true;
    public final ThemeActivity e;

    public f0(ThemeActivity themeActivity, Context context) {
        this.e = themeActivity;
        this.c = context;
    }

    @Override
    public final boolean D(vc9 vc9Var) {
        int i = vc9Var.f;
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
    public final void t(vc9 vc9Var, int i) {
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
        int i15 = vc9Var.f;
        View view = vc9Var.a;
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
                                                        ws7 ws7Var = (ws7) view;
                                                        i13 = themeActivity.nightThemeRow;
                                                        if (i != i13) {
                                                            i14 = themeActivity.browserRow;
                                                            if (i == i14) {
                                                                ws7Var.b(ue6.M0(2131748955, null), ue6.M0(2131748954, null), 2131232037, themeActivity.getMessagesController().S2(), 0, false, true, false);
                                                                return;
                                                            }
                                                            return;
                                                        }
                                                        if (zsb.o != 0) {
                                                            z2 = true;
                                                        }
                                                        if (z2) {
                                                            M03 = zsb.A0();
                                                        } else {
                                                            M03 = ue6.M0(2131753768, "AutoNightThemeOff");
                                                        }
                                                        if (z2) {
                                                            int i16 = zsb.o;
                                                            if (i16 == 1) {
                                                                M04 = ue6.M0(2131753772, "AutoNightScheduled");
                                                            } else if (i16 == 3) {
                                                                M04 = ue6.M0(2131753771, "AutoNightSystemDefault");
                                                            } else {
                                                                M04 = ue6.M0(2131753781, "AutoNightAdaptive");
                                                            }
                                                            M03 = rw6.o(M04, " ", M03);
                                                        }
                                                        ws7Var.b(ue6.M0(2131753769, "AutoNightTheme"), M03, 2131231850, z2, 0, false, true, false);
                                                        return;
                                                    case 11:
                                                        if (this.d) {
                                                            themeActivity.c.G1(themeActivity.b.getMeasuredWidth());
                                                            this.d = false;
                                                            return;
                                                        }
                                                        return;
                                                    case 12:
                                                        qb9 qb9Var = (qb9) view;
                                                        g0 g0Var = (g0) qb9Var.getAdapter();
                                                        g0Var.f();
                                                        int indexOf = g0Var.e.indexOf(g0Var.d.i(false));
                                                        if (indexOf == -1) {
                                                            indexOf = g0Var.b() - 1;
                                                        }
                                                        if (indexOf != -1) {
                                                            ((a86) qb9Var.getLayoutManager()).g1(indexOf, (themeActivity.b.getMeasuredWidth() / 2) - gl.M(42.0f));
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        return;
                                                }
                                            }
                                            ((q78) view).set(themeActivity.getUserConfig().f());
                                            return;
                                        }
                                        u69 u69Var = (u69) view;
                                        if (i == themeActivity.I) {
                                            u69Var.b("save media only from peer chats", "", true, false);
                                            return;
                                        } else {
                                            u69Var.b("save media from all chats", "", true, false);
                                            return;
                                        }
                                    }
                                    ((ge3) view).a();
                                    return;
                                }
                                spb spbVar = (spb) view;
                                spbVar.w = (byte) 48;
                                i8 = themeActivity.backgroundRow;
                                if (i == i8) {
                                    spbVar.setSubtitle(null);
                                    int i17 = zsb.q6;
                                    spbVar.g(i17, i17);
                                    String M05 = ue6.M0(2131752523, null);
                                    i12 = themeActivity.changeUserColor;
                                    if (i12 >= 0) {
                                        z2 = true;
                                    }
                                    spbVar.o(2131232074, M05, z2);
                                    return;
                                } else if (i != themeActivity.z0) {
                                    i9 = themeActivity.createNewThemeRow;
                                    if (i != i9) {
                                        i10 = themeActivity.liteModeRow;
                                        if (i != i10) {
                                            i11 = themeActivity.stickersRow;
                                            if (i == i11) {
                                                spbVar.g(zsb.J5, zsb.G6);
                                                spbVar.o(2131232046, ue6.M0(2131744506, null), true);
                                                spbVar.setSubtitle(ue6.M0(2131744505, null));
                                                spbVar.s = 64;
                                                spbVar.w = (byte) 60;
                                                spbVar.x = 20;
                                                return;
                                            } else if (i == themeActivity.B0) {
                                                spbVar.g(zsb.J5, zsb.G6);
                                                spbVar.o(2131232045, ue6.M0(2131744950, null), false);
                                                spbVar.setSubtitle(ue6.M0(2131744976, null));
                                                spbVar.s = 64;
                                                spbVar.w = (byte) 60;
                                                spbVar.x = 20;
                                                return;
                                            } else {
                                                return;
                                            }
                                        }
                                        spbVar.g(zsb.J5, zsb.G6);
                                        spbVar.o(2131232022, ue6.M0(2131748612, null), true);
                                        spbVar.setSubtitle(ue6.M0(2131748611, null));
                                        spbVar.w = (byte) 60;
                                        spbVar.s = 64;
                                        spbVar.x = 20;
                                        return;
                                    }
                                    spbVar.setSubtitle(null);
                                    int i18 = zsb.q6;
                                    spbVar.g(i18, i18);
                                    spbVar.o(2131232105, ue6.M0(2131751669, null), false);
                                    return;
                                } else {
                                    spbVar.setSubtitle(null);
                                    int i19 = zsb.q6;
                                    spbVar.g(i19, i19);
                                    spbVar.o(2131232408, ue6.M0(2131751238, null), true);
                                    return;
                                }
                            }
                            wpb wpbVar = (wpb) view;
                            if (i == themeActivity.Y) {
                                wpbVar.f(ue6.M0(2131753776, "AutoNightLocation"), zsb.p, true);
                                return;
                            } else if (i == themeActivity.O) {
                                wpbVar.f(ue6.M0(2131751114, "EnableAnimations"), fg7.e1().getBoolean("view_animations", true), true);
                                return;
                            } else if (i == themeActivity.H) {
                                wpbVar.f(ue6.M0(2131745352, "SendByEnter"), fg7.e1().getBoolean("send_by_enter", false), true);
                                return;
                            } else if (i != themeActivity.F) {
                                i4 = themeActivity.raiseToListenRow;
                                if (i == i4) {
                                    wpbVar.g(ue6.M0(2131746146, "RaiseToListen"), ue6.M0(2131746145, "RaiseToListenInfo"), sja.p0, true, true);
                                    return;
                                } else if (i != themeActivity.G) {
                                    i5 = themeActivity.pauseOnRecordRow;
                                    if (i != i5) {
                                        i6 = themeActivity.pauseOnMediaRow;
                                        if (i == i6) {
                                            wpbVar.f(ue6.M0(2131747151, null), sja.C0, true);
                                            return;
                                        } else if (i != themeActivity.E) {
                                            i7 = themeActivity.sensitiveContentRow;
                                            if (i == i7) {
                                                wpbVar.g(ue6.M0(2131745050, null), ue6.M0(2131745049, null), themeActivity.getMessagesController().g5(), true, true);
                                                return;
                                            } else if (i == themeActivity.t0) {
                                                wpbVar.f(ue6.M0(2131753660, "BlurInChat"), sja.f(), true);
                                                return;
                                            } else {
                                                return;
                                            }
                                        } else {
                                            wpbVar.g(ue6.M0(2131751395, "DirectShare"), ue6.M0(2131751394, "DirectShareInfo"), sja.u0, false, true);
                                            return;
                                        }
                                    }
                                    wpbVar.g(ue6.M0(2131747150, null), ue6.M0(2131747149, "PauseMusicOnRecordInfo"), sja.B0, true, true);
                                    return;
                                } else {
                                    wpbVar.g(ue6.M0(2131747972, "NextMediaTap"), ue6.M0(2131747971, "NextMediaTapInfo"), sja.q0, true, true);
                                    return;
                                }
                            } else {
                                wpbVar.g(ue6.M0(2131746144, "RaiseToSpeak"), ue6.M0(2131746143, "RaiseToSpeakInfo"), sja.o0, true, true);
                                return;
                            }
                        }
                        ((oz0) view).setProgress(zsb.q);
                        return;
                    }
                    li5 li5Var = (li5) view;
                    if (i == themeActivity.X) {
                        li5Var.setText(ue6.M0(2131753773, "AutoNightSchedule"));
                        return;
                    } else if (i == themeActivity.e0) {
                        li5Var.setText(ue6.M0(2131753780, "AutoNightBrightness"));
                        return;
                    } else if (i == themeActivity.h0) {
                        li5Var.setText(ue6.M0(2131753774, "AutoNightPreferred"));
                        return;
                    } else if (i == themeActivity.y) {
                        li5Var.setText(ue6.M0(2131745703, "SETTINGS"));
                        return;
                    } else if (i == themeActivity.j0) {
                        if (themeActivity.f == 3) {
                            li5Var.setText(ue6.M0(2131752812, "BuildMyOwnTheme"));
                            return;
                        } else {
                            li5Var.setText(ue6.M0(2131751968, "ColorTheme"));
                            return;
                        }
                    } else if (i == themeActivity.x) {
                        li5Var.setText(ue6.M0(2131743836, "TextSizeHeader"));
                        return;
                    } else if (i == themeActivity.m0) {
                        li5Var.setText(ue6.M0(2131752182, "ChatList"));
                        return;
                    } else if (i == themeActivity.k0) {
                        li5Var.setText(ue6.M0(2131752813, "BubbleRadius"));
                        return;
                    } else if (i == themeActivity.u0) {
                        li5Var.setText(ue6.M0(2131752179, "ChatListSwipeGesture"));
                        return;
                    } else if (i == themeActivity.x0) {
                        li5Var.setText(ue6.M0(2131745371, "SelectTheme"));
                        return;
                    } else if (i == themeActivity.J0) {
                        li5Var.setText(ue6.M0(2131754225, null));
                        return;
                    } else if (i == themeActivity.H0) {
                        li5Var.setText(ue6.M0(2131747484, "OtherSettings"));
                        return;
                    } else if (i == themeActivity.G0) {
                        li5Var.setText(ue6.M0(2131748406, "MediaAndSoundSettings"));
                        return;
                    } else {
                        return;
                    }
                }
                awb awbVar = (awb) view;
                if (i == themeActivity.S) {
                    String M06 = ue6.M0(2131753778, "AutoNightDisabled");
                    if (zsb.o == 0) {
                        z2 = true;
                    }
                    awbVar.a(M06, z2, true);
                    return;
                } else if (i == themeActivity.T) {
                    String M07 = ue6.M0(2131753772, "AutoNightScheduled");
                    if (zsb.o == 1) {
                        z2 = true;
                    }
                    awbVar.a(M07, z2, true);
                    return;
                } else if (i == themeActivity.U) {
                    String M08 = ue6.M0(2131753781, "AutoNightAdaptive");
                    if (zsb.o == 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (themeActivity.V != -1) {
                        z2 = true;
                    }
                    awbVar.a(M08, z, z2);
                    return;
                } else if (i == themeActivity.V) {
                    String M09 = ue6.M0(2131753771, "AutoNightSystemDefault");
                    if (zsb.o != 3) {
                        z3 = false;
                    }
                    awbVar.a(M09, z3, false);
                    return;
                } else {
                    return;
                }
            }
            iqb iqbVar = (iqb) view;
            iqbVar.setFixedSize(0);
            if (i == themeActivity.g0) {
                iqbVar.setText(ue6.a0("AutoNightBrightnessInfo", null, 2131753779, Integer.valueOf((int) (zsb.q * 100.0f))));
                return;
            } else if (i == themeActivity.a0) {
                iqbVar.setText(ThemeActivity.w0());
                return;
            } else if (i == themeActivity.w0) {
                iqbVar.setText(ue6.M0(2131752178, "ChatListSwipeGestureInfo"));
                return;
            } else if (i == themeActivity.I0) {
                iqbVar.setText(ue6.M0(2131748611, "LiteModeInfo"));
                return;
            } else {
                iqbVar.setFixedSize(12);
                iqbVar.setText("");
                return;
            }
        }
        qrb qrbVar = (qrb) view;
        i2 = themeActivity.nightThemeRow;
        if (i == i2) {
            if (zsb.o != 0 && zsb.J != null) {
                qrbVar.c(ue6.M0(2131753769, null), zsb.A0(), false, false);
            } else {
                qrbVar.c(ue6.M0(2131753769, null), ue6.M0(2131753768, null), false, false);
            }
        } else if (i == themeActivity.b0) {
            int i20 = zsb.r;
            int i21 = i20 / 60;
            qrbVar.c(ue6.M0(2131753777, "AutoNightFrom"), String.format("%02d:%02d", Integer.valueOf(i21), Integer.valueOf(i20 - (i21 * 60))), false, true);
        } else if (i == themeActivity.c0) {
            int i22 = zsb.s;
            int i23 = i22 / 60;
            qrbVar.c(ue6.M0(2131753767, "AutoNightTo"), String.format("%02d:%02d", Integer.valueOf(i23), Integer.valueOf(i22 - (i23 * 60))), false, false);
        } else if (i == themeActivity.Z) {
            qrbVar.c(ue6.M0(2131753766, "AutoNightUpdateLocation"), zsb.w, false, false);
        } else if (i == themeActivity.R) {
            int i24 = fg7.e1().getInt("sortContactsBy", 0);
            if (i24 == 0) {
                M02 = ue6.M0(2131751557, "Default");
            } else if (i24 == 1) {
                M02 = ue6.M0(2131745007, "FirstName");
            } else {
                M02 = ue6.M0(2131745006, "LastName");
            }
            qrbVar.c(ue6.M0(2131745011, "SortBy"), M02, false, true);
        } else if (i == themeActivity.Q) {
            qrbVar.b(ue6.M0(2131749010, "ImportContacts"), true);
        } else if (i == themeActivity.L) {
            int i25 = sja.o1;
            if (i25 == 0) {
                M0 = ue6.M0(2131751323, "DistanceUnitsAutomatic");
            } else if (i25 == 1) {
                M0 = ue6.M0(2131751322, "DistanceUnitsKilometers");
            } else {
                M0 = ue6.M0(2131751321, "DistanceUnitsMiles");
            }
            String M010 = ue6.M0(2131751324, "DistanceUnits");
            boolean z4 = themeActivity.Q0;
            if (themeActivity.F0 < 0) {
                z3 = false;
            }
            qrbVar.c(M010, M0, z4, z3);
            themeActivity.Q0 = false;
        } else if (i == themeActivity.M) {
            qrbVar.c(ue6.M0(2131745519, null), s0a.a().a, themeActivity.R0, false);
        } else if (i == themeActivity.N) {
            String M011 = ue6.M0(2131748185, null);
            if (sja.r0) {
                i3 = 2131748183;
            } else {
                i3 = 2131748184;
            }
            qrbVar.c(M011, ue6.M0(i3, null), themeActivity.P0, false);
            themeActivity.P0 = false;
        }
    }

    @Override
    public final vc9 x(ViewGroup viewGroup, int i) {
        ?? frameLayout;
        int i2;
        int i3;
        float f;
        ptb ptbVar;
        boolean z;
        int i4;
        boolean z2;
        int i5;
        int i6;
        wn5 wn5Var;
        int i7;
        int i8;
        int i9 = 3;
        float f2 = 21.0f;
        ThemeActivity themeActivity = this.e;
        Context context = this.c;
        switch (i) {
            case 1:
                ptbVar = new qrb(context);
                break;
            case 2:
                ptbVar = new iqb(context);
                break;
            case 3:
                ptbVar = new lha(context, (jm9) null);
                break;
            case 4:
                frameLayout = new FrameLayout(context);
                frameLayout.setWillNotDraw(false);
                TextView textView = new TextView(context);
                frameLayout.a = textView;
                xtb.X(textView, zsb.G6, null);
                vo8.w(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                if (ue6.a0) {
                    i2 = 5;
                } else {
                    i2 = 3;
                }
                textView.setGravity(i2 | 16);
                boolean z3 = ue6.a0;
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
                frameLayout.addView(textView, rxe.d(-1, -1.0f, i10, f, 0.0f, f2, 0.0f));
                ImageView imageView = new ImageView(context);
                frameLayout.b = imageView;
                xtb.s(imageView, zsb.Di, null, PorterDuff.Mode.MULTIPLY);
                imageView.setImageResource(2131232781);
                if (!ue6.a0) {
                    i9 = 5;
                }
                frameLayout.addView(imageView, rxe.d(19, 14.0f, i9 | 16, 23.0f, 0.0f, 23.0f, 0.0f));
                ptbVar = frameLayout;
                break;
            case 5:
                ptbVar = new li5(context);
                break;
            case 6:
                ptbVar = new mtb(this, context);
                break;
            case 7:
                ptbVar = new wpb(context);
                break;
            case 8:
                ptbVar = new qtb(themeActivity, context);
                break;
            case 9:
                frameLayout = new ntb(context, (byte) 0);
                frameLayout.b = new rb2[2];
                frameLayout.setOrientation(0);
                frameLayout.setPadding(gl.M(21.0f), gl.M(10.0f), gl.M(21.0f), 0);
                int i11 = 0;
                while (true) {
                    rb2[] rb2VarArr = (rb2[]) frameLayout.b;
                    if (i11 < rb2VarArr.length) {
                        if (i11 == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        rb2 rb2Var = new rb2(context, (byte) 0);
                        rb2Var.b = new RectF();
                        TextPaint textPaint = new TextPaint(1);
                        rb2Var.e = textPaint;
                        rb2Var.setWillNotDraw(false);
                        rb2Var.c = z;
                        if (z) {
                            i4 = 2131752180;
                        } else {
                            i4 = 2131752181;
                        }
                        rb2Var.setContentDescription(ue6.M0(i4, null));
                        textPaint.setTextSize(gl.M(13.0f));
                        qb2 qb2Var = new qb2(rb2Var, context);
                        rb2Var.d = qb2Var;
                        qb2Var.setSize(gl.M(20.0f));
                        rb2Var.addView(qb2Var, rxe.d(22, 22.0f, 53, 0.0f, 26.0f, 10.0f, 0.0f));
                        boolean z4 = sja.l1;
                        if (!z ? !z4 : z4) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        qb2Var.a(z2, false);
                        rb2VarArr[i11] = rb2Var;
                        rb2 rb2Var2 = ((rb2[]) frameLayout.b)[i11];
                        if (i11 == 1) {
                            i5 = 10;
                        } else {
                            i5 = 0;
                        }
                        frameLayout.addView(rb2Var2, rxe.m(0.5f, -1, -1, i5, 0, 0));
                        ((rb2[]) frameLayout.b)[i11].setOnClickListener(new v6((byte) 3, frameLayout, z));
                        i11++;
                    } else {
                        ptbVar = frameLayout;
                        break;
                    }
                }
            case 10:
                ptbVar = new ws7(this.c, 21, 60, true, null);
                break;
            case 11:
                this.d = true;
                otb otbVar = new otb(this, this.c, themeActivity, themeActivity.f, themeActivity.e, themeActivity.d);
                themeActivity.c = otbVar;
                otbVar.setDrawDivider(themeActivity.w);
                themeActivity.c.setFocusable(false);
                View view = themeActivity.c;
                view.setLayoutParams(new hc9(-1, gl.M(148.0f)));
                ptbVar = view;
                break;
            case 12:
                final ptb ptbVar2 = new ptb(context, null, (byte) 0);
                ptbVar2.setFocusable(false);
                ptbVar2.setItemAnimator(null);
                ptbVar2.setLayoutAnimation(null);
                ptbVar2.setPadding(gl.M(11.0f), 0, gl.M(11.0f), 0);
                ptbVar2.setClipToPadding(false);
                a86 a86Var = new a86();
                a86Var.i1(0);
                ptbVar2.setLayoutManager(a86Var);
                final g0 g0Var = new g0(themeActivity, context);
                ptbVar2.setAdapter(g0Var);
                ptbVar2.setOnItemClickListener(new eb9() {
                    @Override
                    public final void c(int i12, View view2) {
                        ysb B0;
                        boolean z5;
                        boolean z6;
                        boolean z7;
                        boolean z8;
                        ThemeActivity themeActivity2 = f0.this.e;
                        byte b = themeActivity2.f;
                        if (b == 1) {
                            B0 = zsb.J;
                        } else {
                            B0 = zsb.B0();
                        }
                        ysb ysbVar = B0;
                        g0 g0Var2 = g0Var;
                        if (i12 == g0Var2.b() - 1) {
                            if (b == 1) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            themeActivity2.presentFragment(new pvb(ysbVar, false, 1, false, z8));
                        } else {
                            xsb xsbVar = (xsb) g0Var2.e.get(i12);
                            int i13 = ysbVar.Z;
                            int i14 = xsbVar.a;
                            if (i13 != i14) {
                                if (b == 1) {
                                    z7 = true;
                                } else {
                                    z7 = false;
                                }
                                zsb.I1(ysbVar, z7, i14, view2);
                                m04.q(ysbVar, xsbVar.a);
                                zsb.K1(themeActivity2);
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
                                themeActivity2.presentFragment(new pvb(ysbVar, false, 1, z5, z6));
                            }
                        }
                        int left = view2.getLeft();
                        int right = view2.getRight();
                        int M = gl.M(52.0f);
                        int i15 = left - M;
                        ptb ptbVar3 = ptbVar2;
                        if (i15 < 0) {
                            ptbVar3.A0(i15, 0, null);
                        } else {
                            int i16 = right + M;
                            if (i16 > ptbVar3.getMeasuredWidth()) {
                                ptbVar3.A0(i16 - ptbVar3.getMeasuredWidth(), 0, null);
                            }
                        }
                        int childCount = ptbVar3.getChildCount();
                        for (int i17 = 0; i17 < childCount; i17++) {
                            View childAt = ptbVar3.getChildAt(i17);
                            if (childAt instanceof ThemeActivity.InnerAccentView) {
                                ((ThemeActivity.InnerAccentView) childAt).a(true);
                            }
                        }
                    }
                });
                ptbVar2.setOnItemLongClickListener((gb9) new q1a(this, g0Var, (byte) 11));
                ptbVar2.setLayoutParams(new hc9(-1, gl.M(62.0f)));
                ptbVar = ptbVar2;
                break;
            case 13:
                ptbVar = new ktb(themeActivity, context);
                break;
            case 14:
            case 18:
            default:
                ptbVar = new spb(context);
                break;
            case 15:
                i6 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                ptbVar = new klb(context, i6);
                break;
            case 16:
                wn5Var = ((org.telegram.ui.ActionBar.e) themeActivity).parentLayout;
                View b88Var = new b88(context, wn5Var, 0);
                b88Var.setImportantForAccessibility(4);
                ptbVar = b88Var;
                break;
            case 17:
                View ge3Var = new ge3(context, themeActivity, themeActivity.f);
                ge3Var.setFocusable(false);
                ge3Var.setLayoutParams(new hc9(-1, -2));
                ptbVar = ge3Var;
                break;
            case 19:
                ptbVar = new u69(context, false);
                break;
            case 20:
                i7 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                ?? qb9Var = new qb9(context, null);
                qb9Var.f3 = new ArrayList();
                qb9Var.h3 = i7;
                qb9Var.setPadding(0, gl.M(12.0f), 0, gl.M(12.0f));
                qb9Var.setFocusable(false);
                qb9Var.setItemAnimator(null);
                qb9Var.setLayoutAnimation(null);
                a86 a86Var2 = new a86(0, false);
                qb9Var.g3 = a86Var2;
                qb9Var.setLayoutManager(a86Var2);
                qb9Var.setAdapter(new ir(qb9Var, (byte) 0));
                qb9Var.i(new jr(qb9Var, (byte) 0));
                qb9Var.setOnItemClickListener(new hr((Object) qb9Var, themeActivity, context, (byte) 0));
                qb9Var.F1();
                ptbVar = qb9Var;
                break;
            case 21:
                i8 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                ptbVar = new q78(i8, 0L, themeActivity.getResourceProvider(), this.c);
                break;
        }
        return new vc9(ptbVar);
    }

    @Override
    public final void y(vc9 vc9Var) {
        boolean z;
        if (vc9Var.f == 4) {
            awb awbVar = (awb) vc9Var.a;
            if (vc9Var.b() == zsb.o) {
                z = true;
            } else {
                z = false;
            }
            awbVar.setTypeChecked(z);
        }
    }
}
