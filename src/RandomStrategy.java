public class RandomStrategy
{
    class Random implements Strategy
    {
        @Override
        public String getMove(String playerMove)
        {
            String computerMove = "";
            int randomNum = (int)(Math.random() * 3);
            switch (randomNum)
            {
                case 0:
                    computerMove = "R";
                    break;
                case 1:
                    computerMove = "P";
                    break;
                case 2:
                    computerMove = "S";
                    break;
                default:
                    computerMove = "X";
                    break;
            }
            return computerMove;
        }
    }
}
