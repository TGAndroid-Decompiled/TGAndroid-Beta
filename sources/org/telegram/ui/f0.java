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
public final class f0 extends sb9 {
    public final Context c;
    public boolean d = true;
    public final ThemeActivity e;

    public f0(ThemeActivity themeActivity, Context context) {
        this.e = themeActivity;
        this.c = context;
    }

    @Override
    public final boolean D(yc9 yc9Var) {
        int i = yc9Var.f;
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
    public final void t(yc9 yc9Var, int i) {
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
        int i15 = yc9Var.f;
        View view = yc9Var.a;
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
                                                        zs7 zs7Var = (zs7) view;
                                                        i13 = themeActivity.nightThemeRow;
                                                        if (i != i13) {
                                                            i14 = themeActivity.browserRow;
                                                            if (i == i14) {
                                                                zs7Var.b(ve6.M0(2131748955, null), ve6.M0(2131748954, null), 2131232037, themeActivity.getMessagesController().S2(), 0, false, true, false);
                                                                return;
                                                            }
                                                            return;
                                                        }
                                                        if (ctb.o != 0) {
                                                            z2 = true;
                                                        }
                                                        if (z2) {
                                                            M03 = ctb.A0();
                                                        } else {
                                                            M03 = ve6.M0(2131753768, "AutoNightThemeOff");
                                                        }
                                                        if (z2) {
                                                            int i16 = ctb.o;
                                                            if (i16 == 1) {
                                                                M04 = ve6.M0(2131753772, "AutoNightScheduled");
                                                            } else if (i16 == 3) {
                                                                M04 = ve6.M0(2131753771, "AutoNightSystemDefault");
                                                            } else {
                                                                M04 = ve6.M0(2131753781, "AutoNightAdaptive");
                                                            }
                                                            M03 = sw6.o(M04, " ", M03);
                                                        }
                                                        zs7Var.b(ve6.M0(2131753769, "AutoNightTheme"), M03, 2131231850, z2, 0, false, true, false);
                                                        return;
                                                    case 11:
                                                        if (this.d) {
                                                            themeActivity.c.G1(themeActivity.b.getMeasuredWidth());
                                                            this.d = false;
                                                            return;
                                                        }
                                                        return;
                                                    case 12:
                                                        tb9 tb9Var = (tb9) view;
                                                        g0 g0Var = (g0) tb9Var.getAdapter();
                                                        g0Var.f();
                                                        int indexOf = g0Var.e.indexOf(g0Var.d.i(false));
                                                        if (indexOf == -1) {
                                                            indexOf = g0Var.b() - 1;
                                                        }
                                                        if (indexOf != -1) {
                                                            ((b86) tb9Var.getLayoutManager()).g1(indexOf, (themeActivity.b.getMeasuredWidth() / 2) - gl.M(42.0f));
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        return;
                                                }
                                            }
                                            ((t78) view).set(themeActivity.getUserConfig().f());
                                            return;
                                        }
                                        x69 x69Var = (x69) view;
                                        if (i == themeActivity.I) {
                                            x69Var.b("save media only from peer chats", "", true, false);
                                            return;
                                        } else {
                                            x69Var.b("save media from all chats", "", true, false);
                                            return;
                                        }
                                    }
                                    ((ge3) view).a();
                                    return;
                                }
                                vpb vpbVar = (vpb) view;
                                vpbVar.w = (byte) 48;
                                i8 = themeActivity.backgroundRow;
                                if (i == i8) {
                                    vpbVar.setSubtitle(null);
                                    int i17 = ctb.q6;
                                    vpbVar.g(i17, i17);
                                    String M05 = ve6.M0(2131752523, null);
                                    i12 = themeActivity.changeUserColor;
                                    if (i12 >= 0) {
                                        z2 = true;
                                    }
                                    vpbVar.o(2131232074, M05, z2);
                                    return;
                                } else if (i != themeActivity.z0) {
                                    i9 = themeActivity.createNewThemeRow;
                                    if (i != i9) {
                                        i10 = themeActivity.liteModeRow;
                                        if (i != i10) {
                                            i11 = themeActivity.stickersRow;
                                            if (i == i11) {
                                                vpbVar.g(ctb.J5, ctb.G6);
                                                vpbVar.o(2131232046, ve6.M0(2131744506, null), true);
                                                vpbVar.setSubtitle(ve6.M0(2131744505, null));
                                                vpbVar.s = 64;
                                                vpbVar.w = (byte) 60;
                                                vpbVar.x = 20;
                                                return;
                                            } else if (i == themeActivity.B0) {
                                                vpbVar.g(ctb.J5, ctb.G6);
                                                vpbVar.o(2131232045, ve6.M0(2131744950, null), false);
                                                vpbVar.setSubtitle(ve6.M0(2131744976, null));
                                                vpbVar.s = 64;
                                                vpbVar.w = (byte) 60;
                                                vpbVar.x = 20;
                                                return;
                                            } else {
                                                return;
                                            }
                                        }
                                        vpbVar.g(ctb.J5, ctb.G6);
                                        vpbVar.o(2131232022, ve6.M0(2131748612, null), true);
                                        vpbVar.setSubtitle(ve6.M0(2131748611, null));
                                        vpbVar.w = (byte) 60;
                                        vpbVar.s = 64;
                                        vpbVar.x = 20;
                                        return;
                                    }
                                    vpbVar.setSubtitle(null);
                                    int i18 = ctb.q6;
                                    vpbVar.g(i18, i18);
                                    vpbVar.o(2131232105, ve6.M0(2131751669, null), false);
                                    return;
                                } else {
                                    vpbVar.setSubtitle(null);
                                    int i19 = ctb.q6;
                                    vpbVar.g(i19, i19);
                                    vpbVar.o(2131232408, ve6.M0(2131751238, null), true);
                                    return;
                                }
                            }
                            zpb zpbVar = (zpb) view;
                            if (i == themeActivity.Y) {
                                zpbVar.f(ve6.M0(2131753776, "AutoNightLocation"), ctb.p, true);
                                return;
                            } else if (i == themeActivity.O) {
                                zpbVar.f(ve6.M0(2131751114, "EnableAnimations"), fg7.e1().getBoolean("view_animations", true), true);
                                return;
                            } else if (i == themeActivity.H) {
                                zpbVar.f(ve6.M0(2131745352, "SendByEnter"), fg7.e1().getBoolean("send_by_enter", false), true);
                                return;
                            } else if (i != themeActivity.F) {
                                i4 = themeActivity.raiseToListenRow;
                                if (i == i4) {
                                    zpbVar.g(ve6.M0(2131746146, "RaiseToListen"), ve6.M0(2131746145, "RaiseToListenInfo"), vja.p0, true, true);
                                    return;
                                } else if (i != themeActivity.G) {
                                    i5 = themeActivity.pauseOnRecordRow;
                                    if (i != i5) {
                                        i6 = themeActivity.pauseOnMediaRow;
                                        if (i == i6) {
                                            zpbVar.f(ve6.M0(2131747151, null), vja.C0, true);
                                            return;
                                        } else if (i != themeActivity.E) {
                                            i7 = themeActivity.sensitiveContentRow;
                                            if (i == i7) {
                                                zpbVar.g(ve6.M0(2131745050, null), ve6.M0(2131745049, null), themeActivity.getMessagesController().g5(), true, true);
                                                return;
                                            } else if (i == themeActivity.t0) {
                                                zpbVar.f(ve6.M0(2131753660, "BlurInChat"), vja.f(), true);
                                                return;
                                            } else {
                                                return;
                                            }
                                        } else {
                                            zpbVar.g(ve6.M0(2131751395, "DirectShare"), ve6.M0(2131751394, "DirectShareInfo"), vja.u0, false, true);
                                            return;
                                        }
                                    }
                                    zpbVar.g(ve6.M0(2131747150, null), ve6.M0(2131747149, "PauseMusicOnRecordInfo"), vja.B0, true, true);
                                    return;
                                } else {
                                    zpbVar.g(ve6.M0(2131747972, "NextMediaTap"), ve6.M0(2131747971, "NextMediaTapInfo"), vja.q0, true, true);
                                    return;
                                }
                            } else {
                                zpbVar.g(ve6.M0(2131746144, "RaiseToSpeak"), ve6.M0(2131746143, "RaiseToSpeakInfo"), vja.o0, true, true);
                                return;
                            }
                        }
                        ((oz0) view).setProgress(ctb.q);
                        return;
                    }
                    mi5 mi5Var = (mi5) view;
                    if (i == themeActivity.X) {
                        mi5Var.setText(ve6.M0(2131753773, "AutoNightSchedule"));
                        return;
                    } else if (i == themeActivity.e0) {
                        mi5Var.setText(ve6.M0(2131753780, "AutoNightBrightness"));
                        return;
                    } else if (i == themeActivity.h0) {
                        mi5Var.setText(ve6.M0(2131753774, "AutoNightPreferred"));
                        return;
                    } else if (i == themeActivity.y) {
                        mi5Var.setText(ve6.M0(2131745703, "SETTINGS"));
                        return;
                    } else if (i == themeActivity.j0) {
                        if (themeActivity.f == 3) {
                            mi5Var.setText(ve6.M0(2131752812, "BuildMyOwnTheme"));
                            return;
                        } else {
                            mi5Var.setText(ve6.M0(2131751968, "ColorTheme"));
                            return;
                        }
                    } else if (i == themeActivity.x) {
                        mi5Var.setText(ve6.M0(2131743836, "TextSizeHeader"));
                        return;
                    } else if (i == themeActivity.m0) {
                        mi5Var.setText(ve6.M0(2131752182, "ChatList"));
                        return;
                    } else if (i == themeActivity.k0) {
                        mi5Var.setText(ve6.M0(2131752813, "BubbleRadius"));
                        return;
                    } else if (i == themeActivity.u0) {
                        mi5Var.setText(ve6.M0(2131752179, "ChatListSwipeGesture"));
                        return;
                    } else if (i == themeActivity.x0) {
                        mi5Var.setText(ve6.M0(2131745371, "SelectTheme"));
                        return;
                    } else if (i == themeActivity.J0) {
                        mi5Var.setText(ve6.M0(2131754225, null));
                        return;
                    } else if (i == themeActivity.H0) {
                        mi5Var.setText(ve6.M0(2131747484, "OtherSettings"));
                        return;
                    } else if (i == themeActivity.G0) {
                        mi5Var.setText(ve6.M0(2131748406, "MediaAndSoundSettings"));
                        return;
                    } else {
                        return;
                    }
                }
                dwb dwbVar = (dwb) view;
                if (i == themeActivity.S) {
                    String M06 = ve6.M0(2131753778, "AutoNightDisabled");
                    if (ctb.o == 0) {
                        z2 = true;
                    }
                    dwbVar.a(M06, z2, true);
                    return;
                } else if (i == themeActivity.T) {
                    String M07 = ve6.M0(2131753772, "AutoNightScheduled");
                    if (ctb.o == 1) {
                        z2 = true;
                    }
                    dwbVar.a(M07, z2, true);
                    return;
                } else if (i == themeActivity.U) {
                    String M08 = ve6.M0(2131753781, "AutoNightAdaptive");
                    if (ctb.o == 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (themeActivity.V != -1) {
                        z2 = true;
                    }
                    dwbVar.a(M08, z, z2);
                    return;
                } else if (i == themeActivity.V) {
                    String M09 = ve6.M0(2131753771, "AutoNightSystemDefault");
                    if (ctb.o != 3) {
                        z3 = false;
                    }
                    dwbVar.a(M09, z3, false);
                    return;
                } else {
                    return;
                }
            }
            lqb lqbVar = (lqb) view;
            lqbVar.setFixedSize(0);
            if (i == themeActivity.g0) {
                lqbVar.setText(ve6.a0("AutoNightBrightnessInfo", null, 2131753779, Integer.valueOf((int) (ctb.q * 100.0f))));
                return;
            } else if (i == themeActivity.a0) {
                lqbVar.setText(ThemeActivity.w0());
                return;
            } else if (i == themeActivity.w0) {
                lqbVar.setText(ve6.M0(2131752178, "ChatListSwipeGestureInfo"));
                return;
            } else if (i == themeActivity.I0) {
                lqbVar.setText(ve6.M0(2131748611, "LiteModeInfo"));
                return;
            } else {
                lqbVar.setFixedSize(12);
                lqbVar.setText("");
                return;
            }
        }
        trb trbVar = (trb) view;
        i2 = themeActivity.nightThemeRow;
        if (i == i2) {
            if (ctb.o != 0 && ctb.J != null) {
                trbVar.c(ve6.M0(2131753769, null), ctb.A0(), false, false);
            } else {
                trbVar.c(ve6.M0(2131753769, null), ve6.M0(2131753768, null), false, false);
            }
        } else if (i == themeActivity.b0) {
            int i20 = ctb.r;
            int i21 = i20 / 60;
            trbVar.c(ve6.M0(2131753777, "AutoNightFrom"), String.format("%02d:%02d", Integer.valueOf(i21), Integer.valueOf(i20 - (i21 * 60))), false, true);
        } else if (i == themeActivity.c0) {
            int i22 = ctb.s;
            int i23 = i22 / 60;
            trbVar.c(ve6.M0(2131753767, "AutoNightTo"), String.format("%02d:%02d", Integer.valueOf(i23), Integer.valueOf(i22 - (i23 * 60))), false, false);
        } else if (i == themeActivity.Z) {
            trbVar.c(ve6.M0(2131753766, "AutoNightUpdateLocation"), ctb.w, false, false);
        } else if (i == themeActivity.R) {
            int i24 = fg7.e1().getInt("sortContactsBy", 0);
            if (i24 == 0) {
                M02 = ve6.M0(2131751557, "Default");
            } else if (i24 == 1) {
                M02 = ve6.M0(2131745007, "FirstName");
            } else {
                M02 = ve6.M0(2131745006, "LastName");
            }
            trbVar.c(ve6.M0(2131745011, "SortBy"), M02, false, true);
        } else if (i == themeActivity.Q) {
            trbVar.b(ve6.M0(2131749010, "ImportContacts"), true);
        } else if (i == themeActivity.L) {
            int i25 = vja.o1;
            if (i25 == 0) {
                M0 = ve6.M0(2131751323, "DistanceUnitsAutomatic");
            } else if (i25 == 1) {
                M0 = ve6.M0(2131751322, "DistanceUnitsKilometers");
            } else {
                M0 = ve6.M0(2131751321, "DistanceUnitsMiles");
            }
            String M010 = ve6.M0(2131751324, "DistanceUnits");
            boolean z4 = themeActivity.Q0;
            if (themeActivity.F0 < 0) {
                z3 = false;
            }
            trbVar.c(M010, M0, z4, z3);
            themeActivity.Q0 = false;
        } else if (i == themeActivity.M) {
            trbVar.c(ve6.M0(2131745519, null), u0a.a().a, themeActivity.R0, false);
        } else if (i == themeActivity.N) {
            String M011 = ve6.M0(2131748185, null);
            if (vja.r0) {
                i3 = 2131748183;
            } else {
                i3 = 2131748184;
            }
            trbVar.c(M011, ve6.M0(i3, null), themeActivity.P0, false);
            themeActivity.P0 = false;
        }
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        ?? frameLayout;
        int i2;
        int i3;
        float f;
        stb stbVar;
        boolean z;
        int i4;
        boolean z2;
        int i5;
        int i6;
        xn5 xn5Var;
        int i7;
        int i8;
        int i9 = 3;
        float f2 = 21.0f;
        ThemeActivity themeActivity = this.e;
        Context context = this.c;
        switch (i) {
            case 1:
                stbVar = new trb(context);
                break;
            case 2:
                stbVar = new lqb(context);
                break;
            case 3:
                stbVar = new oha(context, (mm9) null);
                break;
            case 4:
                frameLayout = new FrameLayout(context);
                frameLayout.setWillNotDraw(false);
                TextView textView = new TextView(context);
                frameLayout.a = textView;
                aub.X(textView, ctb.G6, null);
                yo8.w(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                if (ve6.a0) {
                    i2 = 5;
                } else {
                    i2 = 3;
                }
                textView.setGravity(i2 | 16);
                boolean z3 = ve6.a0;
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
                frameLayout.addView(textView, uxe.d(-1, -1.0f, i10, f, 0.0f, f2, 0.0f));
                ImageView imageView = new ImageView(context);
                frameLayout.b = imageView;
                aub.s(imageView, ctb.Di, null, PorterDuff.Mode.MULTIPLY);
                imageView.setImageResource(2131232781);
                if (!ve6.a0) {
                    i9 = 5;
                }
                frameLayout.addView(imageView, uxe.d(19, 14.0f, i9 | 16, 23.0f, 0.0f, 23.0f, 0.0f));
                stbVar = frameLayout;
                break;
            case 5:
                stbVar = new mi5(context);
                break;
            case 6:
                stbVar = new ptb(this, context);
                break;
            case 7:
                stbVar = new zpb(context);
                break;
            case 8:
                stbVar = new ttb(themeActivity, context);
                break;
            case 9:
                frameLayout = new qtb(context, (byte) 0);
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
                        rb2Var.setContentDescription(ve6.M0(i4, null));
                        textPaint.setTextSize(gl.M(13.0f));
                        qb2 qb2Var = new qb2(rb2Var, context);
                        rb2Var.d = qb2Var;
                        qb2Var.setSize(gl.M(20.0f));
                        rb2Var.addView(qb2Var, uxe.d(22, 22.0f, 53, 0.0f, 26.0f, 10.0f, 0.0f));
                        boolean z4 = vja.l1;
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
                        frameLayout.addView(rb2Var2, uxe.m(0.5f, -1, -1, i5, 0, 0));
                        ((rb2[]) frameLayout.b)[i11].setOnClickListener(new v6((byte) 3, frameLayout, z));
                        i11++;
                    } else {
                        stbVar = frameLayout;
                        break;
                    }
                }
            case 10:
                stbVar = new zs7(this.c, 21, 60, true, null);
                break;
            case 11:
                this.d = true;
                rtb rtbVar = new rtb(this, this.c, themeActivity, themeActivity.f, themeActivity.e, themeActivity.d);
                themeActivity.c = rtbVar;
                rtbVar.setDrawDivider(themeActivity.w);
                themeActivity.c.setFocusable(false);
                View view = themeActivity.c;
                view.setLayoutParams(new kc9(-1, gl.M(148.0f)));
                stbVar = view;
                break;
            case 12:
                final stb stbVar2 = new stb(context, null, (byte) 0);
                stbVar2.setFocusable(false);
                stbVar2.setItemAnimator(null);
                stbVar2.setLayoutAnimation(null);
                stbVar2.setPadding(gl.M(11.0f), 0, gl.M(11.0f), 0);
                stbVar2.setClipToPadding(false);
                b86 b86Var = new b86();
                b86Var.i1(0);
                stbVar2.setLayoutManager(b86Var);
                final g0 g0Var = new g0(themeActivity, context);
                stbVar2.setAdapter(g0Var);
                stbVar2.setOnItemClickListener(new hb9() {
                    @Override
                    public final void c(int i12, View view2) {
                        btb B0;
                        boolean z5;
                        boolean z6;
                        boolean z7;
                        boolean z8;
                        ThemeActivity themeActivity2 = f0.this.e;
                        byte b = themeActivity2.f;
                        if (b == 1) {
                            B0 = ctb.J;
                        } else {
                            B0 = ctb.B0();
                        }
                        btb btbVar = B0;
                        g0 g0Var2 = g0Var;
                        if (i12 == g0Var2.b() - 1) {
                            if (b == 1) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            themeActivity2.presentFragment(new svb(btbVar, false, 1, false, z8));
                        } else {
                            atb atbVar = (atb) g0Var2.e.get(i12);
                            int i13 = btbVar.Z;
                            int i14 = atbVar.a;
                            if (i13 != i14) {
                                if (b == 1) {
                                    z7 = true;
                                } else {
                                    z7 = false;
                                }
                                ctb.I1(btbVar, z7, i14, view2);
                                n04.q(btbVar, atbVar.a);
                                ctb.K1(themeActivity2);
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
                                themeActivity2.presentFragment(new svb(btbVar, false, 1, z5, z6));
                            }
                        }
                        int left = view2.getLeft();
                        int right = view2.getRight();
                        int M = gl.M(52.0f);
                        int i15 = left - M;
                        stb stbVar3 = stbVar2;
                        if (i15 < 0) {
                            stbVar3.A0(i15, 0, null);
                        } else {
                            int i16 = right + M;
                            if (i16 > stbVar3.getMeasuredWidth()) {
                                stbVar3.A0(i16 - stbVar3.getMeasuredWidth(), 0, null);
                            }
                        }
                        int childCount = stbVar3.getChildCount();
                        for (int i17 = 0; i17 < childCount; i17++) {
                            View childAt = stbVar3.getChildAt(i17);
                            if (childAt instanceof ThemeActivity.InnerAccentView) {
                                ((ThemeActivity.InnerAccentView) childAt).a(true);
                            }
                        }
                    }
                });
                stbVar2.setOnItemLongClickListener((jb9) new t1a(this, g0Var, (byte) 11));
                stbVar2.setLayoutParams(new kc9(-1, gl.M(62.0f)));
                stbVar = stbVar2;
                break;
            case 13:
                stbVar = new ntb(themeActivity, context);
                break;
            case 14:
            case 18:
            default:
                stbVar = new vpb(context);
                break;
            case 15:
                i6 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                stbVar = new nlb(context, i6);
                break;
            case 16:
                xn5Var = ((org.telegram.ui.ActionBar.e) themeActivity).parentLayout;
                View e88Var = new e88(context, xn5Var, 0);
                e88Var.setImportantForAccessibility(4);
                stbVar = e88Var;
                break;
            case 17:
                View ge3Var = new ge3(context, themeActivity, themeActivity.f);
                ge3Var.setFocusable(false);
                ge3Var.setLayoutParams(new kc9(-1, -2));
                stbVar = ge3Var;
                break;
            case 19:
                stbVar = new x69(context, false);
                break;
            case 20:
                i7 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                ?? tb9Var = new tb9(context, null);
                tb9Var.f3 = new ArrayList();
                tb9Var.h3 = i7;
                tb9Var.setPadding(0, gl.M(12.0f), 0, gl.M(12.0f));
                tb9Var.setFocusable(false);
                tb9Var.setItemAnimator(null);
                tb9Var.setLayoutAnimation(null);
                b86 b86Var2 = new b86(0, false);
                tb9Var.g3 = b86Var2;
                tb9Var.setLayoutManager(b86Var2);
                tb9Var.setAdapter(new ir(tb9Var, (byte) 0));
                tb9Var.i(new jr(tb9Var, (byte) 0));
                tb9Var.setOnItemClickListener(new hr((Object) tb9Var, themeActivity, context, (byte) 0));
                tb9Var.F1();
                stbVar = tb9Var;
                break;
            case 21:
                i8 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                stbVar = new t78(i8, 0L, themeActivity.getResourceProvider(), this.c);
                break;
        }
        return new yc9(stbVar);
    }

    @Override
    public final void y(yc9 yc9Var) {
        boolean z;
        if (yc9Var.f == 4) {
            dwb dwbVar = (dwb) yc9Var.a;
            if (yc9Var.b() == ctb.o) {
                z = true;
            } else {
                z = false;
            }
            dwbVar.setTypeChecked(z);
        }
    }
}
