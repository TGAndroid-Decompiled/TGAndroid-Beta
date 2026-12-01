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
public final class f0 extends tb9 {
    public final Context c;
    public boolean d = true;
    public final ThemeActivity e;

    public f0(ThemeActivity themeActivity, Context context) {
        this.e = themeActivity;
        this.c = context;
    }

    @Override
    public final boolean D(zc9 zc9Var) {
        int i = zc9Var.f;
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
    public final void t(zc9 zc9Var, int i) {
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
        int i15 = zc9Var.f;
        View view = zc9Var.a;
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
                                                        at7 at7Var = (at7) view;
                                                        i13 = themeActivity.nightThemeRow;
                                                        if (i != i13) {
                                                            i14 = themeActivity.browserRow;
                                                            if (i == i14) {
                                                                at7Var.b(ue6.M0(2131748955, null), ue6.M0(2131748954, null), 2131232037, themeActivity.getMessagesController().S2(), 0, false, true, false);
                                                                return;
                                                            }
                                                            return;
                                                        }
                                                        if (etb.o != 0) {
                                                            z2 = true;
                                                        }
                                                        if (z2) {
                                                            M03 = etb.A0();
                                                        } else {
                                                            M03 = ue6.M0(2131753768, "AutoNightThemeOff");
                                                        }
                                                        if (z2) {
                                                            int i16 = etb.o;
                                                            if (i16 == 1) {
                                                                M04 = ue6.M0(2131753772, "AutoNightScheduled");
                                                            } else if (i16 == 3) {
                                                                M04 = ue6.M0(2131753771, "AutoNightSystemDefault");
                                                            } else {
                                                                M04 = ue6.M0(2131753781, "AutoNightAdaptive");
                                                            }
                                                            M03 = rw6.o(M04, " ", M03);
                                                        }
                                                        at7Var.b(ue6.M0(2131753769, "AutoNightTheme"), M03, 2131231850, z2, 0, false, true, false);
                                                        return;
                                                    case 11:
                                                        if (this.d) {
                                                            themeActivity.c.G1(themeActivity.b.getMeasuredWidth());
                                                            this.d = false;
                                                            return;
                                                        }
                                                        return;
                                                    case 12:
                                                        ub9 ub9Var = (ub9) view;
                                                        g0 g0Var = (g0) ub9Var.getAdapter();
                                                        g0Var.f();
                                                        int indexOf = g0Var.e.indexOf(g0Var.d.i(false));
                                                        if (indexOf == -1) {
                                                            indexOf = g0Var.b() - 1;
                                                        }
                                                        if (indexOf != -1) {
                                                            ((a86) ub9Var.getLayoutManager()).g1(indexOf, (themeActivity.b.getMeasuredWidth() / 2) - gl.M(42.0f));
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        return;
                                                }
                                            }
                                            ((u78) view).set(themeActivity.getUserConfig().f());
                                            return;
                                        }
                                        z69 z69Var = (z69) view;
                                        if (i == themeActivity.I) {
                                            z69Var.b("save media only from peer chats", "", true, false);
                                            return;
                                        } else {
                                            z69Var.b("save media from all chats", "", true, false);
                                            return;
                                        }
                                    }
                                    ((ge3) view).a();
                                    return;
                                }
                                xpb xpbVar = (xpb) view;
                                xpbVar.w = (byte) 48;
                                i8 = themeActivity.backgroundRow;
                                if (i == i8) {
                                    xpbVar.setSubtitle(null);
                                    int i17 = etb.q6;
                                    xpbVar.g(i17, i17);
                                    String M05 = ue6.M0(2131752523, null);
                                    i12 = themeActivity.changeUserColor;
                                    if (i12 >= 0) {
                                        z2 = true;
                                    }
                                    xpbVar.o(2131232074, M05, z2);
                                    return;
                                } else if (i != themeActivity.z0) {
                                    i9 = themeActivity.createNewThemeRow;
                                    if (i != i9) {
                                        i10 = themeActivity.liteModeRow;
                                        if (i != i10) {
                                            i11 = themeActivity.stickersRow;
                                            if (i == i11) {
                                                xpbVar.g(etb.J5, etb.G6);
                                                xpbVar.o(2131232046, ue6.M0(2131744504, null), true);
                                                xpbVar.setSubtitle(ue6.M0(2131744503, null));
                                                xpbVar.s = 64;
                                                xpbVar.w = (byte) 60;
                                                xpbVar.x = 20;
                                                return;
                                            } else if (i == themeActivity.B0) {
                                                xpbVar.g(etb.J5, etb.G6);
                                                xpbVar.o(2131232045, ue6.M0(2131744948, null), false);
                                                xpbVar.setSubtitle(ue6.M0(2131744974, null));
                                                xpbVar.s = 64;
                                                xpbVar.w = (byte) 60;
                                                xpbVar.x = 20;
                                                return;
                                            } else {
                                                return;
                                            }
                                        }
                                        xpbVar.g(etb.J5, etb.G6);
                                        xpbVar.o(2131232022, ue6.M0(2131748612, null), true);
                                        xpbVar.setSubtitle(ue6.M0(2131748611, null));
                                        xpbVar.w = (byte) 60;
                                        xpbVar.s = 64;
                                        xpbVar.x = 20;
                                        return;
                                    }
                                    xpbVar.setSubtitle(null);
                                    int i18 = etb.q6;
                                    xpbVar.g(i18, i18);
                                    xpbVar.o(2131232105, ue6.M0(2131751669, null), false);
                                    return;
                                } else {
                                    xpbVar.setSubtitle(null);
                                    int i19 = etb.q6;
                                    xpbVar.g(i19, i19);
                                    xpbVar.o(2131232408, ue6.M0(2131751238, null), true);
                                    return;
                                }
                            }
                            bqb bqbVar = (bqb) view;
                            if (i == themeActivity.Y) {
                                bqbVar.f(ue6.M0(2131753776, "AutoNightLocation"), etb.p, true);
                                return;
                            } else if (i == themeActivity.O) {
                                bqbVar.f(ue6.M0(2131751114, "EnableAnimations"), fg7.e1().getBoolean("view_animations", true), true);
                                return;
                            } else if (i == themeActivity.H) {
                                bqbVar.f(ue6.M0(2131745350, "SendByEnter"), fg7.e1().getBoolean("send_by_enter", false), true);
                                return;
                            } else if (i != themeActivity.F) {
                                i4 = themeActivity.raiseToListenRow;
                                if (i == i4) {
                                    bqbVar.g(ue6.M0(2131746144, "RaiseToListen"), ue6.M0(2131746143, "RaiseToListenInfo"), wja.p0, true, true);
                                    return;
                                } else if (i != themeActivity.G) {
                                    i5 = themeActivity.pauseOnRecordRow;
                                    if (i != i5) {
                                        i6 = themeActivity.pauseOnMediaRow;
                                        if (i == i6) {
                                            bqbVar.f(ue6.M0(2131747149, null), wja.C0, true);
                                            return;
                                        } else if (i != themeActivity.E) {
                                            i7 = themeActivity.sensitiveContentRow;
                                            if (i == i7) {
                                                bqbVar.g(ue6.M0(2131745048, null), ue6.M0(2131745047, null), themeActivity.getMessagesController().g5(), true, true);
                                                return;
                                            } else if (i == themeActivity.t0) {
                                                bqbVar.f(ue6.M0(2131753660, "BlurInChat"), wja.f(), true);
                                                return;
                                            } else {
                                                return;
                                            }
                                        } else {
                                            bqbVar.g(ue6.M0(2131751395, "DirectShare"), ue6.M0(2131751394, "DirectShareInfo"), wja.u0, false, true);
                                            return;
                                        }
                                    }
                                    bqbVar.g(ue6.M0(2131747148, null), ue6.M0(2131747147, "PauseMusicOnRecordInfo"), wja.B0, true, true);
                                    return;
                                } else {
                                    bqbVar.g(ue6.M0(2131747970, "NextMediaTap"), ue6.M0(2131747969, "NextMediaTapInfo"), wja.q0, true, true);
                                    return;
                                }
                            } else {
                                bqbVar.g(ue6.M0(2131746142, "RaiseToSpeak"), ue6.M0(2131746141, "RaiseToSpeakInfo"), wja.o0, true, true);
                                return;
                            }
                        }
                        ((oz0) view).setProgress(etb.q);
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
                        li5Var.setText(ue6.M0(2131745701, "SETTINGS"));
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
                        li5Var.setText(ue6.M0(2131743834, "TextSizeHeader"));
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
                        li5Var.setText(ue6.M0(2131745369, "SelectTheme"));
                        return;
                    } else if (i == themeActivity.J0) {
                        li5Var.setText(ue6.M0(2131754225, null));
                        return;
                    } else if (i == themeActivity.H0) {
                        li5Var.setText(ue6.M0(2131747482, "OtherSettings"));
                        return;
                    } else if (i == themeActivity.G0) {
                        li5Var.setText(ue6.M0(2131748406, "MediaAndSoundSettings"));
                        return;
                    } else {
                        return;
                    }
                }
                fwb fwbVar = (fwb) view;
                if (i == themeActivity.S) {
                    String M06 = ue6.M0(2131753778, "AutoNightDisabled");
                    if (etb.o == 0) {
                        z2 = true;
                    }
                    fwbVar.a(M06, z2, true);
                    return;
                } else if (i == themeActivity.T) {
                    String M07 = ue6.M0(2131753772, "AutoNightScheduled");
                    if (etb.o == 1) {
                        z2 = true;
                    }
                    fwbVar.a(M07, z2, true);
                    return;
                } else if (i == themeActivity.U) {
                    String M08 = ue6.M0(2131753781, "AutoNightAdaptive");
                    if (etb.o == 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (themeActivity.V != -1) {
                        z2 = true;
                    }
                    fwbVar.a(M08, z, z2);
                    return;
                } else if (i == themeActivity.V) {
                    String M09 = ue6.M0(2131753771, "AutoNightSystemDefault");
                    if (etb.o != 3) {
                        z3 = false;
                    }
                    fwbVar.a(M09, z3, false);
                    return;
                } else {
                    return;
                }
            }
            nqb nqbVar = (nqb) view;
            nqbVar.setFixedSize(0);
            if (i == themeActivity.g0) {
                nqbVar.setText(ue6.a0("AutoNightBrightnessInfo", null, 2131753779, Integer.valueOf((int) (etb.q * 100.0f))));
                return;
            } else if (i == themeActivity.a0) {
                nqbVar.setText(ThemeActivity.x0());
                return;
            } else if (i == themeActivity.w0) {
                nqbVar.setText(ue6.M0(2131752178, "ChatListSwipeGestureInfo"));
                return;
            } else if (i == themeActivity.I0) {
                nqbVar.setText(ue6.M0(2131748611, "LiteModeInfo"));
                return;
            } else {
                nqbVar.setFixedSize(12);
                nqbVar.setText("");
                return;
            }
        }
        vrb vrbVar = (vrb) view;
        i2 = themeActivity.nightThemeRow;
        if (i == i2) {
            if (etb.o != 0 && etb.J != null) {
                vrbVar.c(ue6.M0(2131753769, null), etb.A0(), false, false);
            } else {
                vrbVar.c(ue6.M0(2131753769, null), ue6.M0(2131753768, null), false, false);
            }
        } else if (i == themeActivity.b0) {
            int i20 = etb.r;
            int i21 = i20 / 60;
            vrbVar.c(ue6.M0(2131753777, "AutoNightFrom"), String.format("%02d:%02d", Integer.valueOf(i21), Integer.valueOf(i20 - (i21 * 60))), false, true);
        } else if (i == themeActivity.c0) {
            int i22 = etb.s;
            int i23 = i22 / 60;
            vrbVar.c(ue6.M0(2131753767, "AutoNightTo"), String.format("%02d:%02d", Integer.valueOf(i23), Integer.valueOf(i22 - (i23 * 60))), false, false);
        } else if (i == themeActivity.Z) {
            vrbVar.c(ue6.M0(2131753766, "AutoNightUpdateLocation"), etb.w, false, false);
        } else if (i == themeActivity.R) {
            int i24 = fg7.e1().getInt("sortContactsBy", 0);
            if (i24 == 0) {
                M02 = ue6.M0(2131751557, "Default");
            } else if (i24 == 1) {
                M02 = ue6.M0(2131745005, "FirstName");
            } else {
                M02 = ue6.M0(2131745004, "LastName");
            }
            vrbVar.c(ue6.M0(2131745009, "SortBy"), M02, false, true);
        } else if (i == themeActivity.Q) {
            vrbVar.b(ue6.M0(2131749010, "ImportContacts"), true);
        } else if (i == themeActivity.L) {
            int i25 = wja.o1;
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
            vrbVar.c(M010, M0, z4, z3);
            themeActivity.Q0 = false;
        } else if (i == themeActivity.M) {
            vrbVar.c(ue6.M0(2131745517, null), w0a.a().a, themeActivity.R0, false);
        } else if (i == themeActivity.N) {
            String M011 = ue6.M0(2131748185, null);
            if (wja.r0) {
                i3 = 2131748183;
            } else {
                i3 = 2131748184;
            }
            vrbVar.c(M011, ue6.M0(i3, null), themeActivity.P0, false);
            themeActivity.P0 = false;
        }
    }

    @Override
    public final zc9 x(ViewGroup viewGroup, int i) {
        ?? frameLayout;
        int i2;
        int i3;
        float f;
        utb utbVar;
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
                utbVar = new vrb(context);
                break;
            case 2:
                utbVar = new nqb(context);
                break;
            case 3:
                utbVar = new pha(context, (nm9) null);
                break;
            case 4:
                frameLayout = new FrameLayout(context);
                frameLayout.setWillNotDraw(false);
                TextView textView = new TextView(context);
                frameLayout.a = textView;
                cub.X(textView, etb.G6, null);
                zo8.w(textView, 1, 16.0f, 1, 1);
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
                frameLayout.addView(textView, vxe.d(-1, -1.0f, i10, f, 0.0f, f2, 0.0f));
                ImageView imageView = new ImageView(context);
                frameLayout.b = imageView;
                cub.s(imageView, etb.Di, null, PorterDuff.Mode.MULTIPLY);
                imageView.setImageResource(2131232782);
                if (!ue6.a0) {
                    i9 = 5;
                }
                frameLayout.addView(imageView, vxe.d(19, 14.0f, i9 | 16, 23.0f, 0.0f, 23.0f, 0.0f));
                utbVar = frameLayout;
                break;
            case 5:
                utbVar = new li5(context);
                break;
            case 6:
                utbVar = new rtb(this, context);
                break;
            case 7:
                utbVar = new bqb(context);
                break;
            case 8:
                utbVar = new vtb(themeActivity, context);
                break;
            case 9:
                frameLayout = new stb(context, (byte) 0);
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
                        rb2Var.addView(qb2Var, vxe.d(22, 22.0f, 53, 0.0f, 26.0f, 10.0f, 0.0f));
                        boolean z4 = wja.l1;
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
                        frameLayout.addView(rb2Var2, vxe.m(0.5f, -1, -1, i5, 0, 0));
                        ((rb2[]) frameLayout.b)[i11].setOnClickListener(new v6((byte) 3, frameLayout, z));
                        i11++;
                    } else {
                        utbVar = frameLayout;
                        break;
                    }
                }
            case 10:
                utbVar = new at7(this.c, 21, 60, true, null);
                break;
            case 11:
                this.d = true;
                ttb ttbVar = new ttb(this, this.c, themeActivity, themeActivity.f, themeActivity.e, themeActivity.d);
                themeActivity.c = ttbVar;
                ttbVar.setDrawDivider(themeActivity.w);
                themeActivity.c.setFocusable(false);
                View view = themeActivity.c;
                view.setLayoutParams(new lc9(-1, gl.M(148.0f)));
                utbVar = view;
                break;
            case 12:
                final utb utbVar2 = new utb(context, null, (byte) 0);
                utbVar2.setFocusable(false);
                utbVar2.setItemAnimator(null);
                utbVar2.setLayoutAnimation(null);
                utbVar2.setPadding(gl.M(11.0f), 0, gl.M(11.0f), 0);
                utbVar2.setClipToPadding(false);
                a86 a86Var = new a86();
                a86Var.i1(0);
                utbVar2.setLayoutManager(a86Var);
                final g0 g0Var = new g0(themeActivity, context);
                utbVar2.setAdapter(g0Var);
                utbVar2.setOnItemClickListener(new ib9() {
                    @Override
                    public final void c(int i12, View view2) {
                        dtb B0;
                        boolean z5;
                        boolean z6;
                        boolean z7;
                        boolean z8;
                        ThemeActivity themeActivity2 = f0.this.e;
                        byte b = themeActivity2.f;
                        if (b == 1) {
                            B0 = etb.J;
                        } else {
                            B0 = etb.B0();
                        }
                        dtb dtbVar = B0;
                        g0 g0Var2 = g0Var;
                        if (i12 == g0Var2.b() - 1) {
                            if (b == 1) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            themeActivity2.presentFragment(new uvb(dtbVar, false, 1, false, z8));
                        } else {
                            ctb ctbVar = (ctb) g0Var2.e.get(i12);
                            int i13 = dtbVar.Z;
                            int i14 = ctbVar.a;
                            if (i13 != i14) {
                                if (b == 1) {
                                    z7 = true;
                                } else {
                                    z7 = false;
                                }
                                etb.I1(dtbVar, z7, i14, view2);
                                m04.q(dtbVar, ctbVar.a);
                                etb.K1(themeActivity2);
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
                                themeActivity2.presentFragment(new uvb(dtbVar, false, 1, z5, z6));
                            }
                        }
                        int left = view2.getLeft();
                        int right = view2.getRight();
                        int M = gl.M(52.0f);
                        int i15 = left - M;
                        utb utbVar3 = utbVar2;
                        if (i15 < 0) {
                            utbVar3.A0(i15, 0, null);
                        } else {
                            int i16 = right + M;
                            if (i16 > utbVar3.getMeasuredWidth()) {
                                utbVar3.A0(i16 - utbVar3.getMeasuredWidth(), 0, null);
                            }
                        }
                        int childCount = utbVar3.getChildCount();
                        for (int i17 = 0; i17 < childCount; i17++) {
                            View childAt = utbVar3.getChildAt(i17);
                            if (childAt instanceof ThemeActivity.InnerAccentView) {
                                ((ThemeActivity.InnerAccentView) childAt).a(true);
                            }
                        }
                    }
                });
                utbVar2.setOnItemLongClickListener((kb9) new u1a(this, g0Var, (byte) 11));
                utbVar2.setLayoutParams(new lc9(-1, gl.M(62.0f)));
                utbVar = utbVar2;
                break;
            case 13:
                utbVar = new ptb(themeActivity, context);
                break;
            case 14:
            case 18:
            default:
                utbVar = new xpb(context);
                break;
            case 15:
                i6 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                utbVar = new olb(context, i6);
                break;
            case 16:
                wn5Var = ((org.telegram.ui.ActionBar.e) themeActivity).parentLayout;
                View f88Var = new f88(context, wn5Var, 0);
                f88Var.setImportantForAccessibility(4);
                utbVar = f88Var;
                break;
            case 17:
                View ge3Var = new ge3(context, themeActivity, themeActivity.f);
                ge3Var.setFocusable(false);
                ge3Var.setLayoutParams(new lc9(-1, -2));
                utbVar = ge3Var;
                break;
            case 19:
                utbVar = new z69(context, false);
                break;
            case 20:
                i7 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                ?? ub9Var = new ub9(context, null);
                ub9Var.f3 = new ArrayList();
                ub9Var.h3 = i7;
                ub9Var.setPadding(0, gl.M(12.0f), 0, gl.M(12.0f));
                ub9Var.setFocusable(false);
                ub9Var.setItemAnimator(null);
                ub9Var.setLayoutAnimation(null);
                a86 a86Var2 = new a86(0, false);
                ub9Var.g3 = a86Var2;
                ub9Var.setLayoutManager(a86Var2);
                ub9Var.setAdapter(new ir(ub9Var, (byte) 0));
                ub9Var.i(new jr(ub9Var, (byte) 0));
                ub9Var.setOnItemClickListener(new hr((Object) ub9Var, themeActivity, context, (byte) 0));
                ub9Var.F1();
                utbVar = ub9Var;
                break;
            case 21:
                i8 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                utbVar = new u78(i8, 0L, themeActivity.getResourceProvider(), this.c);
                break;
        }
        return new zc9(utbVar);
    }

    @Override
    public final void y(zc9 zc9Var) {
        boolean z;
        if (zc9Var.f == 4) {
            fwb fwbVar = (fwb) zc9Var.a;
            if (zc9Var.b() == etb.o) {
                z = true;
            } else {
                z = false;
            }
            fwbVar.setTypeChecked(z);
        }
    }
}
