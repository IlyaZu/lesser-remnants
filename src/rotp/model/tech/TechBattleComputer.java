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
import rotp.model.ships.ShipComputer;
import rotp.model.ships.ShipDesign;

public final class TechBattleComputer extends Tech {
    public int mark;
    public int baseComputerCost;

    public TechBattleComputer (int lv, int seq, boolean b, TechCategory c) {
        super(Tech.BATTLE_COMPUTER, seq, lv, c, "COMPUTER_");
        free = b;

        switch(typeSeq) {
                case 0:
                mark = 0;
                baseComputerCost = 0;
                break;
            case 1:
                mark = 1;
                baseComputerCost = 61;
                break;
            case 2:
                mark = 2;
                baseComputerCost = 73;
                iconFilename = "TECH_BATTLE_COMPUTER_02";
                break;
            case 3:
                mark = 3;
                baseComputerCost = 86;
                iconFilename = "TECH_BATTLE_COMPUTER_03";
                break;
            case 4:
                mark = 4;
                baseComputerCost = 99;
                iconFilename = "TECH_BATTLE_COMPUTER_04";
                break;
            case 5:
                mark = 5;
                baseComputerCost = 111;
                iconFilename = "TECH_BATTLE_COMPUTER_05";
                break;
            case 6:
                mark = 6;
                baseComputerCost = 124;
                iconFilename = "TECH_BATTLE_COMPUTER_06";
                break;
            case 7:
                mark = 7;
                baseComputerCost = 136;
                iconFilename = "TECH_BATTLE_COMPUTER_07";
                break;
            case 8:
                mark = 8;
                baseComputerCost = 149;
                iconFilename = "TECH_BATTLE_COMPUTER_08";
                break;
            case 9:
                mark = 9;
                baseComputerCost = 162;
                iconFilename = "TECH_BATTLE_COMPUTER_09";
                break;
            case 10:
                mark = 10;
                baseComputerCost = 174;
                iconFilename = "TECH_BATTLE_COMPUTER_10";
                break;
            case 11:
                mark = 11;
                baseComputerCost = 187;
                iconFilename = "TECH_BATTLE_COMPUTER_11";
                break;
        }
    }
    
    @Override
    public boolean canBeMiniaturized()      { return true; }
    @Override
    public float warModeFactor()           { return 2; }
    @Override
    public boolean isObsolete(Empire c) {
        return (c.tech().topBattleComputerTech() != null) && (level < c.tech().topBattleComputerTech().level);
    }
    @Override
    public float baseValue(Empire c)   { return c.ai().scientist().baseValue(this); }
    @Override
    public void provideBenefits(Empire c) {
        super.provideBenefits(c);
        if (!isObsolete(c)) {
            c.tech().topBattleComputerTech(this);
            c.tech().updateMissileBase();
        }
        ShipComputer sh = new ShipComputer(this);
        c.shipLab().addComputer(sh);
    }
    @Override
    public float baseCost(ShipDesign d) {
        switch(d.size()) {
            case ShipDesign.SMALL:  return 3 + mark;
            case ShipDesign.MEDIUM: return 16 + (4*mark);
            case ShipDesign.LARGE:  return 80 + (20*mark);
            case ShipDesign.HUGE:   return 400 + (100*mark);
        }
        return 0;
    }
    @Override
    public float baseSize(ShipDesign d) {
        switch(d.size()) {
            case ShipDesign.SMALL:  return 1 + (2*mark);
            case ShipDesign.MEDIUM: return 5*mark;
            case ShipDesign.LARGE:  return 10 + (10*mark);
            case ShipDesign.HUGE:   return 50 + (50*mark);
        }
        return 0;
    }
    @Override
    public float basePower(ShipDesign d) {
        switch(d.size()) {
            case ShipDesign.SMALL:  return 1 + (2*mark);
            case ShipDesign.MEDIUM: return 5*mark;
            case ShipDesign.LARGE:  return 10 + (10*mark);
            case ShipDesign.HUGE:   return 50 + (50*mark);
        }
        return 0;
    }
}
