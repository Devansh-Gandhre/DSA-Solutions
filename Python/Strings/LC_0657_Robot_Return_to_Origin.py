class Solution:
    def judgeCircle(self, moves: str) -> bool:
        x = 0
        y = 0
        for i in moves:
            match i:   
                case 'U':
                    y += 1
                case "D":
                    y -= 1
                case 'L':
                    x -= 1
                case 'R':
                    x += 1
        if x == 0 and y == 0:
            return True
        else:
            return False