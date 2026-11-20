/*
 * Copyright 2015-2020 Ray Fowler
 * Modifications Copyright 2024-2026 Ilya Zushinskiy
 * 
 * Licensed under the GNU General Public License, Version 3 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 * 
 *     https://www.gnu.org/licenses/gpl-3.0.html
 * 
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package rotp.model.tech;

import rotp.model.empires.Empire;
import rotp.model.ships.ShipDesign;
import rotp.model.ships.ShipShield;

public final class TechDeflectorShield extends Tech {
    public int damage;
    public int baseShieldCost;

    public TechDeflectorShield (int lv, int seq, boolean b, TechCategory c) {
        super(Tech.DEFLECTOR_SHIELD, seq, lv, c, "DEFLECTOR_");
        free = b;

        switch(typeSeq) {
            case 0:
                damage = 0;
                baseShieldCost = 0;
                free = true;
                break;
            case 1:
                damage = 1;
                baseShieldCost = 75;
                free = true;
                iconFilename = "TECH_DEFLECTOR_SHIELDS_01";
                break;
            case 2:
                damage = 2;
                baseShieldCost = 89;
                iconFilename = "TECH_DEFLECTOR_SHIELDS_02";
                break;
            case 3:
                damage = 3;
                baseShieldCost = 103;
                iconFilename = "TECH_DEFLECTOR_SHIELDS_03";
                break;
            case 4:
                damage = 4;
                baseShieldCost = 117;
                iconFilename = "TECH_DEFLECTOR_SHIELDS_04";
                break;
            case 5:
                damage = 5;
                baseShieldCost = 130;
                iconFilename = "TECH_DEFLECTOR_SHIELDS_05";
                break;
            case 6:
                damage = 6;
                baseShieldCost = 144;
                iconFilename = "TECH_DEFLECTOR_SHIELDS_06";
                break;
            case 7:
                damage = 7;
                baseShieldCost = 158;
                iconFilename = "TECH_DEFLECTOR_SHIELDS_07";
                break;
            case 8:
                damage = 9;
                baseShieldCost = 172;
                iconFilename = "TECH_DEFLECTOR_SHIELDS_09";
                break;
            case 9:
                damage = 11;
                baseShieldCost = 186;
                iconFilename = "TECH_DEFLECTOR_SHIELDS_11";
                break;
            case 10:
                damage = 13;
                baseShieldCost = 199;
                iconFilename = "TECH_DEFLECTOR_SHIELDS_13";
                break;
            case 11:
                damage = 15;
                baseShieldCost = 213;
                iconFilename = "TECH_DEFLECTOR_SHIELDS_15";
                break;
        }
    }
    
    @Override
    public boolean canBeMiniaturized()      { return true; }
    @Override
    public float warModeFactor()        { return 2; }
    @Override
    public boolean isObsolete(Empire c) {
        return damage < c.tech().maxDeflectorShieldLevel();
    }
    @Override
    public float baseValue(Empire c) { return c.ai().scientist().baseValue(this); }
    @Override
    public void provideBenefits(Empire c) {
        super.provideBenefits(c);
        if (!isObsolete(c)) {
            c.tech().topDeflectorShieldTech(this);
            c.tech().updateMissileBase();
        }
        ShipShield sh = new ShipShield(this);
        c.shipLab().addShield(sh);
    }
    public int ranking() {
        return damage <= 7 ? damage : (int) (7 + ((damage-7) /2));
    }
    @Override
    public float baseCost(ShipDesign d) {
        switch(d.size()) {
            case ShipDesign.SMALL  : return 2.5f + (.5f*ranking());
            case ShipDesign.MEDIUM : return 16  + (3*ranking());
            case ShipDesign.LARGE  : return 100 + (20*ranking());
            case ShipDesign.HUGE   : return 625 + (125*ranking());
        }
        return 0;
    }
    @Override
    public float baseSize(ShipDesign d) {
        switch(d.size()) {
            case ShipDesign.SMALL  : return 5*ranking();
            case ShipDesign.MEDIUM : return 5  + (15*ranking());
            case ShipDesign.LARGE  : return 30 + (30*ranking());
            case ShipDesign.HUGE   : return 125 + (125*ranking());
        }
        return 0;
    }
    @Override
    public float basePower(ShipDesign d) {
        switch(d.size()) {
            case ShipDesign.SMALL  : return 5*ranking();
            case ShipDesign.MEDIUM : return 5  + (15*ranking());
            case ShipDesign.LARGE  : return 30 + (30*ranking());
            case ShipDesign.HUGE   : return 125 + (125*ranking());
        }
        return 0;
    }
}
