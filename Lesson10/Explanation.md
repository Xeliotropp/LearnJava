###printf() - formatted printing
      "%[arg$][flags][width][.precision]conversion"

      ---

      arg$: (optional) a number followed by a dollar sign which indicates which of
      the following arguments to use
      arguments start at 1, this can be replaced with a less-than symbol which
      specifies that the argument from the
      previous placeholder should be used

      ---

      flags: (optional)
      + = outputs a plus
      , = comman grouping separator
      ( = negative numbers are enclosed in ()
      space = displays a minus if negative, space if positive

      ---

      width
      0 = zero padding
      number = right justfied padding
      negative number = left justfied padding

      ---

      .precision: specifies how many symbols after the decimal point to be written
      out, for example: %.2f will show two
      character after the decimal point
      
      ---

      conversion: (required) it specifies the data type of the argument
      %s - string
      %d - integer
      %c - character
      %f - double
      %b - boolean
      
      
*NOTE: When using printf() it won't add a new line, you should do it yourself by using \n at the end of a sentence.*
