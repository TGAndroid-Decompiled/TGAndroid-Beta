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
public final class f0 extends k99 {
    public final Context c;
    public boolean d = true;
    public final ThemeActivity e;

    public f0(ThemeActivity themeActivity, Context context) {
        this.e = themeActivity;
        this.c = context;
    }

    @Override
    public final boolean D(na9 na9Var) {
        int i = na9Var.f;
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
    public final void t(na9 na9Var, int i) {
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
        int i15 = na9Var.f;
        View view = na9Var.a;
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
                                                        pq7 pq7Var = (pq7) view;
                                                        i13 = themeActivity.nightThemeRow;
                                                        if (i != i13) {
                                                            i14 = themeActivity.browserRow;
                                                            if (i == i14) {
                                                                pq7Var.b(sc6.M0(2131748955, null), sc6.M0(2131748954, null), 2131232037, themeActivity.getMessagesController().S2(), 0, false, true, false);
                                                                return;
                                                            }
                                                            return;
                                                        }
                                                        if (pqb.o != 0) {
                                                            z2 = true;
                                                        }
                                                        if (z2) {
                                                            M03 = pqb.A0();
                                                        } else {
                                                            M03 = sc6.M0(2131753768, "AutoNightThemeOff");
                                                        }
                                                        if (z2) {
                                                            int i16 = pqb.o;
                                                            if (i16 == 1) {
                                                                M04 = sc6.M0(2131753772, "AutoNightScheduled");
                                                            } else if (i16 == 3) {
                                                                M04 = sc6.M0(2131753771, "AutoNightSystemDefault");
                                                            } else {
                                                                M04 = sc6.M0(2131753781, "AutoNightAdaptive");
                                                            }
                                                            M03 = me4.y(M04, " ", M03);
                                                        }
                                                        pq7Var.b(sc6.M0(2131753769, "AutoNightTheme"), M03, 2131231850, z2, 0, false, true, false);
                                                        return;
                                                    case 11:
                                                        if (this.d) {
                                                            themeActivity.c.D1(themeActivity.b.getMeasuredWidth());
                                                            this.d = false;
                                                            return;
                                                        }
                                                        return;
                                                    case 12:
                                                        l99 l99Var = (l99) view;
                                                        g0 g0Var = (g0) l99Var.getAdapter();
                                                        g0Var.f();
                                                        int indexOf = g0Var.e.indexOf(g0Var.d.i(false));
                                                        if (indexOf == -1) {
                                                            indexOf = g0Var.b() - 1;
                                                        }
                                                        if (indexOf != -1) {
                                                            ((a66) l99Var.getLayoutManager()).g1(indexOf, (themeActivity.b.getMeasuredWidth() / 2) - gl.M(42.0f));
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        return;
                                                }
                                            }
                                            ((j58) view).set(themeActivity.getUserConfig().f());
                                            return;
                                        }
                                        p49 p49Var = (p49) view;
                                        if (i == themeActivity.I) {
                                            p49Var.b("save media only from peer chats", "", true, false);
                                            return;
                                        } else {
                                            p49Var.b("save media from all chats", "", true, false);
                                            return;
                                        }
                                    }
                                    ((jd3) view).a();
                                    return;
                                }
                                hnb hnbVar = (hnb) view;
                                hnbVar.w = (byte) 48;
                                i8 = themeActivity.backgroundRow;
                                if (i == i8) {
                                    hnbVar.setSubtitle(null);
                                    int i17 = pqb.q6;
                                    hnbVar.g(i17, i17);
                                    String M05 = sc6.M0(2131752523, null);
                                    i12 = themeActivity.changeUserColor;
                                    if (i12 >= 0) {
                                        z2 = true;
                                    }
                                    hnbVar.o(2131232074, M05, z2);
                                    return;
                                } else if (i != themeActivity.z0) {
                                    i9 = themeActivity.createNewThemeRow;
                                    if (i != i9) {
                                        i10 = themeActivity.liteModeRow;
                                        if (i != i10) {
                                            i11 = themeActivity.stickersRow;
                                            if (i == i11) {
                                                hnbVar.g(pqb.J5, pqb.G6);
                                                hnbVar.o(2131232046, sc6.M0(2131744506, null), true);
                                                hnbVar.setSubtitle(sc6.M0(2131744505, null));
                                                hnbVar.s = 64;
                                                hnbVar.w = (byte) 60;
                                                hnbVar.x = 20;
                                                return;
                                            } else if (i == themeActivity.B0) {
                                                hnbVar.g(pqb.J5, pqb.G6);
                                                hnbVar.o(2131232045, sc6.M0(2131744950, null), false);
                                                hnbVar.setSubtitle(sc6.M0(2131744976, null));
                                                hnbVar.s = 64;
                                                hnbVar.w = (byte) 60;
                                                hnbVar.x = 20;
                                                return;
                                            } else {
                                                return;
                                            }
                                        }
                                        hnbVar.g(pqb.J5, pqb.G6);
                                        hnbVar.o(2131232022, sc6.M0(2131748612, null), true);
                                        hnbVar.setSubtitle(sc6.M0(2131748611, null));
                                        hnbVar.w = (byte) 60;
                                        hnbVar.s = 64;
                                        hnbVar.x = 20;
                                        return;
                                    }
                                    hnbVar.setSubtitle(null);
                                    int i18 = pqb.q6;
                                    hnbVar.g(i18, i18);
                                    hnbVar.o(2131232105, sc6.M0(2131751669, null), false);
                                    return;
                                } else {
                                    hnbVar.setSubtitle(null);
                                    int i19 = pqb.q6;
                                    hnbVar.g(i19, i19);
                                    hnbVar.o(2131232408, sc6.M0(2131751238, null), true);
                                    return;
                                }
                            }
                            lnb lnbVar = (lnb) view;
                            if (i == themeActivity.Y) {
                                lnbVar.f(sc6.M0(2131753776, "AutoNightLocation"), pqb.p, true);
                                return;
                            } else if (i == themeActivity.O) {
                                lnbVar.f(sc6.M0(2131751114, "EnableAnimations"), ce7.e1().getBoolean("view_animations", true), true);
                                return;
                            } else if (i == themeActivity.H) {
                                lnbVar.f(sc6.M0(2131745352, "SendByEnter"), ce7.e1().getBoolean("send_by_enter", false), true);
                                return;
                            } else if (i != themeActivity.F) {
                                i4 = themeActivity.raiseToListenRow;
                                if (i == i4) {
                                    lnbVar.g(sc6.M0(2131746146, "RaiseToListen"), sc6.M0(2131746145, "RaiseToListenInfo"), kha.p0, true, true);
                                    return;
                                } else if (i != themeActivity.G) {
                                    i5 = themeActivity.pauseOnRecordRow;
                                    if (i != i5) {
                                        i6 = themeActivity.pauseOnMediaRow;
                                        if (i == i6) {
                                            lnbVar.f(sc6.M0(2131747151, null), kha.C0, true);
                                            return;
                                        } else if (i != themeActivity.E) {
                                            i7 = themeActivity.sensitiveContentRow;
                                            if (i == i7) {
                                                lnbVar.g(sc6.M0(2131745050, null), sc6.M0(2131745049, null), themeActivity.getMessagesController().g5(), true, true);
                                                return;
                                            } else if (i == themeActivity.t0) {
                                                lnbVar.f(sc6.M0(2131753660, "BlurInChat"), kha.f(), true);
                                                return;
                                            } else {
                                                return;
                                            }
                                        } else {
                                            lnbVar.g(sc6.M0(2131751395, "DirectShare"), sc6.M0(2131751394, "DirectShareInfo"), kha.u0, false, true);
                                            return;
                                        }
                                    }
                                    lnbVar.g(sc6.M0(2131747150, null), sc6.M0(2131747149, "PauseMusicOnRecordInfo"), kha.B0, true, true);
                                    return;
                                } else {
                                    lnbVar.g(sc6.M0(2131747972, "NextMediaTap"), sc6.M0(2131747971, "NextMediaTapInfo"), kha.q0, true, true);
                                    return;
                                }
                            } else {
                                lnbVar.g(sc6.M0(2131746144, "RaiseToSpeak"), sc6.M0(2131746143, "RaiseToSpeakInfo"), kha.o0, true, true);
                                return;
                            }
                        }
                        ((dz0) view).setProgress(pqb.q);
                        return;
                    }
                    kg5 kg5Var = (kg5) view;
                    if (i == themeActivity.X) {
                        kg5Var.setText(sc6.M0(2131753773, "AutoNightSchedule"));
                        return;
                    } else if (i == themeActivity.e0) {
                        kg5Var.setText(sc6.M0(2131753780, "AutoNightBrightness"));
                        return;
                    } else if (i == themeActivity.h0) {
                        kg5Var.setText(sc6.M0(2131753774, "AutoNightPreferred"));
                        return;
                    } else if (i == themeActivity.y) {
                        kg5Var.setText(sc6.M0(2131745703, "SETTINGS"));
                        return;
                    } else if (i == themeActivity.j0) {
                        if (themeActivity.f == 3) {
                            kg5Var.setText(sc6.M0(2131752812, "BuildMyOwnTheme"));
                            return;
                        } else {
                            kg5Var.setText(sc6.M0(2131751968, "ColorTheme"));
                            return;
                        }
                    } else if (i == themeActivity.x) {
                        kg5Var.setText(sc6.M0(2131743836, "TextSizeHeader"));
                        return;
                    } else if (i == themeActivity.m0) {
                        kg5Var.setText(sc6.M0(2131752182, "ChatList"));
                        return;
                    } else if (i == themeActivity.k0) {
                        kg5Var.setText(sc6.M0(2131752813, "BubbleRadius"));
                        return;
                    } else if (i == themeActivity.u0) {
                        kg5Var.setText(sc6.M0(2131752179, "ChatListSwipeGesture"));
                        return;
                    } else if (i == themeActivity.x0) {
                        kg5Var.setText(sc6.M0(2131745371, "SelectTheme"));
                        return;
                    } else if (i == themeActivity.J0) {
                        kg5Var.setText(sc6.M0(2131754225, null));
                        return;
                    } else if (i == themeActivity.H0) {
                        kg5Var.setText(sc6.M0(2131747484, "OtherSettings"));
                        return;
                    } else if (i == themeActivity.G0) {
                        kg5Var.setText(sc6.M0(2131748406, "MediaAndSoundSettings"));
                        return;
                    } else {
                        return;
                    }
                }
                qtb qtbVar = (qtb) view;
                if (i == themeActivity.S) {
                    String M06 = sc6.M0(2131753778, "AutoNightDisabled");
                    if (pqb.o == 0) {
                        z2 = true;
                    }
                    qtbVar.a(M06, z2, true);
                    return;
                } else if (i == themeActivity.T) {
                    String M07 = sc6.M0(2131753772, "AutoNightScheduled");
                    if (pqb.o == 1) {
                        z2 = true;
                    }
                    qtbVar.a(M07, z2, true);
                    return;
                } else if (i == themeActivity.U) {
                    String M08 = sc6.M0(2131753781, "AutoNightAdaptive");
                    if (pqb.o == 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (themeActivity.V != -1) {
                        z2 = true;
                    }
                    qtbVar.a(M08, z, z2);
                    return;
                } else if (i == themeActivity.V) {
                    String M09 = sc6.M0(2131753771, "AutoNightSystemDefault");
                    if (pqb.o != 3) {
                        z3 = false;
                    }
                    qtbVar.a(M09, z3, false);
                    return;
                } else {
                    return;
                }
            }
            xnb xnbVar = (xnb) view;
            xnbVar.setFixedSize(0);
            if (i == themeActivity.g0) {
                xnbVar.setText(sc6.a0("AutoNightBrightnessInfo", null, 2131753779, Integer.valueOf((int) (pqb.q * 100.0f))));
                return;
            } else if (i == themeActivity.a0) {
                xnbVar.setText(ThemeActivity.w0());
                return;
            } else if (i == themeActivity.w0) {
                xnbVar.setText(sc6.M0(2131752178, "ChatListSwipeGestureInfo"));
                return;
            } else if (i == themeActivity.I0) {
                xnbVar.setText(sc6.M0(2131748611, "LiteModeInfo"));
                return;
            } else {
                xnbVar.setFixedSize(12);
                xnbVar.setText("");
                return;
            }
        }
        gpb gpbVar = (gpb) view;
        i2 = themeActivity.nightThemeRow;
        if (i == i2) {
            if (pqb.o != 0 && pqb.J != null) {
                gpbVar.c(sc6.M0(2131753769, null), pqb.A0(), false, false);
            } else {
                gpbVar.c(sc6.M0(2131753769, null), sc6.M0(2131753768, null), false, false);
            }
        } else if (i == themeActivity.b0) {
            int i20 = pqb.r;
            int i21 = i20 / 60;
            gpbVar.c(sc6.M0(2131753777, "AutoNightFrom"), String.format("%02d:%02d", Integer.valueOf(i21), Integer.valueOf(i20 - (i21 * 60))), false, true);
        } else if (i == themeActivity.c0) {
            int i22 = pqb.s;
            int i23 = i22 / 60;
            gpbVar.c(sc6.M0(2131753767, "AutoNightTo"), String.format("%02d:%02d", Integer.valueOf(i23), Integer.valueOf(i22 - (i23 * 60))), false, false);
        } else if (i == themeActivity.Z) {
            gpbVar.c(sc6.M0(2131753766, "AutoNightUpdateLocation"), pqb.w, false, false);
        } else if (i == themeActivity.R) {
            int i24 = ce7.e1().getInt("sortContactsBy", 0);
            if (i24 == 0) {
                M02 = sc6.M0(2131751557, "Default");
            } else if (i24 == 1) {
                M02 = sc6.M0(2131745007, "FirstName");
            } else {
                M02 = sc6.M0(2131745006, "LastName");
            }
            gpbVar.c(sc6.M0(2131745011, "SortBy"), M02, false, true);
        } else if (i == themeActivity.Q) {
            gpbVar.b(sc6.M0(2131749010, "ImportContacts"), true);
        } else if (i == themeActivity.L) {
            int i25 = kha.o1;
            if (i25 == 0) {
                M0 = sc6.M0(2131751323, "DistanceUnitsAutomatic");
            } else if (i25 == 1) {
                M0 = sc6.M0(2131751322, "DistanceUnitsKilometers");
            } else {
                M0 = sc6.M0(2131751321, "DistanceUnitsMiles");
            }
            String M010 = sc6.M0(2131751324, "DistanceUnits");
            boolean z4 = themeActivity.Q0;
            if (themeActivity.F0 < 0) {
                z3 = false;
            }
            gpbVar.c(M010, M0, z4, z3);
            themeActivity.Q0 = false;
        } else if (i == themeActivity.M) {
            gpbVar.c(sc6.M0(2131745519, null), ly9.a().a, themeActivity.R0, false);
        } else if (i == themeActivity.N) {
            String M011 = sc6.M0(2131748185, null);
            if (kha.r0) {
                i3 = 2131748183;
            } else {
                i3 = 2131748184;
            }
            gpbVar.c(M011, sc6.M0(i3, null), themeActivity.P0, false);
            themeActivity.P0 = false;
        }
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        ?? frameLayout;
        int i2;
        int i3;
        float f;
        frb frbVar;
        boolean z;
        int i4;
        boolean z2;
        int i5;
        int i6;
        vl5 vl5Var;
        int i7;
        int i8;
        int i9 = 3;
        float f2 = 21.0f;
        ThemeActivity themeActivity = this.e;
        Context context = this.c;
        switch (i) {
            case 1:
                frbVar = new gpb(context);
                break;
            case 2:
                frbVar = new xnb(context);
                break;
            case 3:
                frbVar = new efa(context, (ck9) null);
                break;
            case 4:
                frameLayout = new FrameLayout(context);
                frameLayout.setWillNotDraw(false);
                TextView textView = new TextView(context);
                frameLayout.a = textView;
                nrb.X(textView, pqb.G6, null);
                km8.w(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                if (sc6.a0) {
                    i2 = 5;
                } else {
                    i2 = 3;
                }
                textView.setGravity(i2 | 16);
                boolean z3 = sc6.a0;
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
                frameLayout.addView(textView, que.d(-1, -1.0f, i10, f, 0.0f, f2, 0.0f));
                ImageView imageView = new ImageView(context);
                frameLayout.b = imageView;
                nrb.s(imageView, pqb.Di, null, PorterDuff.Mode.MULTIPLY);
                imageView.setImageResource(2131232781);
                if (!sc6.a0) {
                    i9 = 5;
                }
                frameLayout.addView(imageView, que.d(19, 14.0f, i9 | 16, 23.0f, 0.0f, 23.0f, 0.0f));
                frbVar = frameLayout;
                break;
            case 5:
                frbVar = new kg5(context);
                break;
            case 6:
                frbVar = new crb(this, context);
                break;
            case 7:
                frbVar = new lnb(context);
                break;
            case 8:
                frbVar = new grb(themeActivity, context);
                break;
            case 9:
                frameLayout = new drb(context, (byte) 0);
                frameLayout.b = new wa2[2];
                frameLayout.setOrientation(0);
                frameLayout.setPadding(gl.M(21.0f), gl.M(10.0f), gl.M(21.0f), 0);
                int i11 = 0;
                while (true) {
                    wa2[] wa2VarArr = (wa2[]) frameLayout.b;
                    if (i11 < wa2VarArr.length) {
                        if (i11 == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        wa2 wa2Var = new wa2(context, (byte) 0);
                        wa2Var.b = new RectF();
                        TextPaint textPaint = new TextPaint(1);
                        wa2Var.e = textPaint;
                        wa2Var.setWillNotDraw(false);
                        wa2Var.c = z;
                        if (z) {
                            i4 = 2131752180;
                        } else {
                            i4 = 2131752181;
                        }
                        wa2Var.setContentDescription(sc6.M0(i4, null));
                        textPaint.setTextSize(gl.M(13.0f));
                        va2 va2Var = new va2(wa2Var, context);
                        wa2Var.d = va2Var;
                        va2Var.setSize(gl.M(20.0f));
                        wa2Var.addView(va2Var, que.d(22, 22.0f, 53, 0.0f, 26.0f, 10.0f, 0.0f));
                        boolean z4 = kha.l1;
                        if (!z ? !z4 : z4) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        va2Var.a(z2, false);
                        wa2VarArr[i11] = wa2Var;
                        wa2 wa2Var2 = ((wa2[]) frameLayout.b)[i11];
                        if (i11 == 1) {
                            i5 = 10;
                        } else {
                            i5 = 0;
                        }
                        frameLayout.addView(wa2Var2, que.m(0.5f, -1, -1, i5, 0, 0));
                        ((wa2[]) frameLayout.b)[i11].setOnClickListener(new v6((byte) 3, frameLayout, z));
                        i11++;
                    } else {
                        frbVar = frameLayout;
                        break;
                    }
                }
            case 10:
                frbVar = new pq7(this.c, 21, 60, true, null);
                break;
            case 11:
                this.d = true;
                erb erbVar = new erb(this, this.c, themeActivity, themeActivity.f, themeActivity.e, themeActivity.d);
                themeActivity.c = erbVar;
                erbVar.setDrawDivider(themeActivity.w);
                themeActivity.c.setFocusable(false);
                View view = themeActivity.c;
                view.setLayoutParams(new z99(-1, gl.M(148.0f)));
                frbVar = view;
                break;
            case 12:
                final frb frbVar2 = new frb(context, null, (byte) 0);
                frbVar2.setFocusable(false);
                frbVar2.setItemAnimator(null);
                frbVar2.setLayoutAnimation(null);
                frbVar2.setPadding(gl.M(11.0f), 0, gl.M(11.0f), 0);
                frbVar2.setClipToPadding(false);
                a66 a66Var = new a66();
                a66Var.i1(0);
                frbVar2.setLayoutManager(a66Var);
                final g0 g0Var = new g0(themeActivity, context);
                frbVar2.setAdapter(g0Var);
                frbVar2.setOnItemClickListener(new z89() {
                    @Override
                    public final void e(int i12, View view2) {
                        oqb B0;
                        boolean z5;
                        boolean z6;
                        boolean z7;
                        boolean z8;
                        ThemeActivity themeActivity2 = f0.this.e;
                        byte b = themeActivity2.f;
                        if (b == 1) {
                            B0 = pqb.J;
                        } else {
                            B0 = pqb.B0();
                        }
                        oqb oqbVar = B0;
                        g0 g0Var2 = g0Var;
                        if (i12 == g0Var2.b() - 1) {
                            if (b == 1) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            themeActivity2.presentFragment(new ftb(oqbVar, false, 1, false, z8));
                        } else {
                            nqb nqbVar = (nqb) g0Var2.e.get(i12);
                            int i13 = oqbVar.Z;
                            int i14 = nqbVar.a;
                            if (i13 != i14) {
                                if (b == 1) {
                                    z7 = true;
                                } else {
                                    z7 = false;
                                }
                                pqb.I1(oqbVar, z7, i14, view2);
                                nz3.q(oqbVar, nqbVar.a);
                                pqb.K1(themeActivity2);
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
                                themeActivity2.presentFragment(new ftb(oqbVar, false, 1, z5, z6));
                            }
                        }
                        int left = view2.getLeft();
                        int right = view2.getRight();
                        int M = gl.M(52.0f);
                        int i15 = left - M;
                        frb frbVar3 = frbVar2;
                        if (i15 < 0) {
                            frbVar3.z0(i15, 0, null);
                        } else {
                            int i16 = right + M;
                            if (i16 > frbVar3.getMeasuredWidth()) {
                                frbVar3.z0(i16 - frbVar3.getMeasuredWidth(), 0, null);
                            }
                        }
                        int childCount = frbVar3.getChildCount();
                        for (int i17 = 0; i17 < childCount; i17++) {
                            View childAt = frbVar3.getChildAt(i17);
                            if (childAt instanceof ThemeActivity.InnerAccentView) {
                                ((ThemeActivity.InnerAccentView) childAt).a(true);
                            }
                        }
                    }
                });
                frbVar2.setOnItemLongClickListener((b99) new kz9(this, g0Var, (byte) 11));
                frbVar2.setLayoutParams(new z99(-1, gl.M(62.0f)));
                frbVar = frbVar2;
                break;
            case 13:
                frbVar = new arb(themeActivity, context);
                break;
            case 14:
            case 18:
            default:
                frbVar = new hnb(context);
                break;
            case 15:
                i6 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                frbVar = new bjb(context, i6);
                break;
            case 16:
                vl5Var = ((org.telegram.ui.ActionBar.e) themeActivity).parentLayout;
                View u58Var = new u58(context, vl5Var, 0);
                u58Var.setImportantForAccessibility(4);
                frbVar = u58Var;
                break;
            case 17:
                View jd3Var = new jd3(context, themeActivity, themeActivity.f);
                jd3Var.setFocusable(false);
                jd3Var.setLayoutParams(new z99(-1, -2));
                frbVar = jd3Var;
                break;
            case 19:
                frbVar = new p49(context, false);
                break;
            case 20:
                i7 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                ?? l99Var = new l99(context, null);
                l99Var.f3 = new ArrayList();
                l99Var.h3 = i7;
                l99Var.setPadding(0, gl.M(12.0f), 0, gl.M(12.0f));
                l99Var.setFocusable(false);
                l99Var.setItemAnimator(null);
                l99Var.setLayoutAnimation(null);
                a66 a66Var2 = new a66(0, false);
                l99Var.g3 = a66Var2;
                l99Var.setLayoutManager(a66Var2);
                l99Var.setAdapter(new jr(l99Var, (byte) 0));
                l99Var.i(new kr(l99Var, (byte) 0));
                l99Var.setOnItemClickListener(new ir((Object) l99Var, themeActivity, context, (byte) 0));
                l99Var.C1();
                frbVar = l99Var;
                break;
            case 21:
                i8 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                frbVar = new j58(i8, 0L, themeActivity.getResourceProvider(), this.c);
                break;
        }
        return new na9(frbVar);
    }

    @Override
    public final void y(na9 na9Var) {
        boolean z;
        if (na9Var.f == 4) {
            qtb qtbVar = (qtb) na9Var.a;
            if (na9Var.b() == pqb.o) {
                z = true;
            } else {
                z = false;
            }
            qtbVar.setTypeChecked(z);
        }
    }
}
